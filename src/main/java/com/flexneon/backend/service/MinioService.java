package com.flexneon.backend.service;

import com.flexneon.backend.dto.content.ImageUploadResponse;
import com.flexneon.backend.exception.InvalidFileException;
import com.flexneon.backend.exception.StorageException;
import io.minio.BucketExistsArgs;
import io.minio.GetObjectArgs;
import io.minio.GetObjectResponse;
import io.minio.MakeBucketArgs;
import io.minio.MinioClient;
import io.minio.PutObjectArgs;
import io.minio.RemoveObjectArgs;
import io.minio.StatObjectArgs;
import io.minio.StatObjectResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.InputStream;
import java.util.Set;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class MinioService {

    private static final Set<String> ALLOWED_CONTENT_TYPES = Set.of(
        "image/jpeg",
        "image/jpg",
        "image/png",
        "image/gif",
        "image/webp"
    );

    private static final Set<String> ALLOWED_EXTENSIONS = Set.of(
        "jpg", "jpeg", "png", "gif", "webp"
    );

    private static final long MAX_FILE_SIZE = 10 * 1024 * 1024; // 10MB

    private final MinioClient minioClient;

    @Value("${app.minio.endpoint}")
    private String endpoint;

    @Value("${app.minio.bucket}")
    private String bucketName;

    @Value("${app.public-base-url:http://localhost:8080}")
    private String publicBaseUrl;

    public ImageUploadResponse uploadImage(MultipartFile file, String folder) {
        try {
            log.info("Starting image upload - Size: {} bytes, Folder: {}",
                file.getSize(), folder);

            // Comprehensive file validation
            validateImageFile(file);

            ensureBucketExists();

            // Sanitize folder path (prevent path traversal)
            String normalizedFolder = normalizeFolder(folder);

            // Generate secure filename (don't trust user input)
            String extension = getValidExtension(file.getContentType());
            String objectName = normalizedFolder + UUID.randomUUID() + extension;
            String contentType = file.getContentType();

            try (InputStream stream = file.getInputStream()) {
                minioClient.putObject(
                    PutObjectArgs.builder()
                        .bucket(bucketName)
                        .object(objectName)
                        .stream(stream, file.getSize(), -1)
                        .contentType(contentType)
                        .build()
                );
            }

            String imageUrl = publicBaseUrl + "/api/content/images/" + objectName;
            log.info("Image uploaded successfully - ObjectName: {}", objectName);

            return ImageUploadResponse.builder()
                .imageUrl(imageUrl)
                .publicId(objectName)
                .build();
        } catch (InvalidFileException e) {
            throw e;
        } catch (Exception e) {
            log.error("Failed to upload image to MinIO", e);
            throw new StorageException("Failed to upload image", e);
        }
    }

    private void validateImageFile(MultipartFile file) {
        // 1. Check if file is empty
        if (file == null || file.isEmpty()) {
            throw new InvalidFileException("File is empty");
        }

        // 2. Check file size
        if (file.getSize() > MAX_FILE_SIZE) {
            throw new InvalidFileException("File size exceeds 10MB limit");
        }

        // 3. Validate content type from header
        String contentType = file.getContentType();
        if (contentType == null || !ALLOWED_CONTENT_TYPES.contains(contentType.toLowerCase())) {
            throw new InvalidFileException("Invalid file type. Only images are allowed (JPEG, PNG, GIF, WebP)");
        }

        // 4. Validate file extension
        String originalFilename = file.getOriginalFilename();
        if (originalFilename != null) {
            String extension = getFileExtension(originalFilename).toLowerCase();
            if (!extension.isEmpty() && !ALLOWED_EXTENSIONS.contains(extension)) {
                throw new InvalidFileException("Invalid file extension. Allowed: " + ALLOWED_EXTENSIONS);
            }
        }

        // 5. Verify actual image content (magic number verification)
        try (InputStream stream = file.getInputStream()) {
            BufferedImage image = ImageIO.read(stream);
            if (image == null) {
                throw new InvalidFileException("File is not a valid image");
            }
        } catch (InvalidFileException e) {
            throw e;
        } catch (Exception e) {
            log.error("Failed to verify image content", e);
            throw new InvalidFileException("Failed to verify image content");
        }
    }

    private String getFileExtension(String filename) {
        if (filename == null || filename.isEmpty()) {
            return "";
        }
        int lastDot = filename.lastIndexOf('.');
        return lastDot > 0 ? filename.substring(lastDot + 1) : "";
    }

    private String getValidExtension(String contentType) {
        if (contentType == null) {
            return ".jpg";
        }
        return switch (contentType.toLowerCase()) {
            case "image/jpeg", "image/jpg" -> ".jpg";
            case "image/png" -> ".png";
            case "image/gif" -> ".gif";
            case "image/webp" -> ".webp";
            default -> ".jpg";
        };
    }

    public void deleteImage(String publicId) {
        try {
            // Validate publicId to prevent path traversal
            validateObjectName(publicId);

            log.info("Deleting image from MinIO");

            minioClient.removeObject(
                RemoveObjectArgs.builder()
                    .bucket(bucketName)
                    .object(publicId)
                    .build()
            );

            log.info("Image deleted successfully");
        } catch (InvalidFileException e) {
            throw e;
        } catch (Exception e) {
            log.error("Failed to delete image from MinIO", e);
            throw new StorageException("Failed to delete image", e);
        }
    }

    public GetObjectResponse getImage(String objectName) {
        try {
            return minioClient.getObject(
                GetObjectArgs.builder()
                    .bucket(bucketName)
                    .object(objectName)
                    .build()
            );
        } catch (Exception e) {
            log.error("Failed to fetch image from MinIO", e);
            throw new StorageException("Failed to fetch image", e);
        }
    }

    public String getImageContentType(String objectName) {
        try {
            StatObjectResponse stat = minioClient.statObject(
                StatObjectArgs.builder()
                    .bucket(bucketName)
                    .object(objectName)
                    .build()
            );
            return stat.contentType();
        } catch (Exception e) {
            log.error("Failed to stat image in MinIO", e);
            throw new StorageException("Failed to stat image", e);
        }
    }

    private void validateObjectName(String objectName) {
        if (objectName == null || objectName.isBlank()) {
            throw new InvalidFileException("Object name is empty");
        }

        // Prevent path traversal
        if (objectName.contains("..") || objectName.startsWith("/")) {
            throw new InvalidFileException("Invalid object name");
        }
    }

    private void ensureBucketExists() throws Exception {
        boolean exists = minioClient.bucketExists(
            BucketExistsArgs.builder()
                .bucket(bucketName)
                .build()
        );

        if (!exists) {
            minioClient.makeBucket(
                MakeBucketArgs.builder()
                    .bucket(bucketName)
                    .build()
            );
            log.info("Created missing MinIO bucket: {}", bucketName);
        }
    }

    private String normalizeFolder(String folder) {
        if (folder == null || folder.isBlank()) {
            return "";
        }

        // Prevent path traversal in folder
        if (folder.contains("..")) {
            throw new InvalidFileException("Invalid folder path");
        }

        // Sanitize folder name
        String cleaned = folder.trim()
            .replaceAll("\\.\\.","")  // Remove any ..
            .replaceAll("[^a-zA-Z0-9/_-]", "_")  // Allow only safe characters
            .replaceAll("^/+", "")  // Remove leading slashes
            .replaceAll("/+$", "");  // Remove trailing slashes

        return cleaned.isEmpty() ? "" : cleaned + "/";
    }
}
