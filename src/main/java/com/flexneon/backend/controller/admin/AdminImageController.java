package com.flexneon.backend.controller.admin;

import com.flexneon.backend.dto.content.ImageUploadResponse;
import com.flexneon.backend.service.MinioService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@Slf4j
@RestController
@RequestMapping("/api/admin/images")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
public class AdminImageController {

    private final MinioService minioService;

    @PostMapping("/upload")
    public ResponseEntity<ImageUploadResponse> uploadImage(
        @RequestParam("file") MultipartFile file,
        @RequestParam(value = "folder", required = false) String folder
    ) {
        log.info("Admin uploading image - Filename: {}, Size: {} bytes, Folder: {}",
            file.getOriginalFilename(), file.getSize(), folder);

        if (file.isEmpty()) {
            log.error("Upload failed - file is empty");
            throw new RuntimeException("File is empty");
        }

        ImageUploadResponse response = minioService.uploadImage(file, folder);
        log.info("Image uploaded successfully: {}", response.getPublicId());
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @DeleteMapping("/{publicId}")
    public ResponseEntity<Void> deleteImage(@PathVariable String publicId) {
        log.info("Admin deleting image with public ID: {}", publicId);
        minioService.deleteImage(publicId);
        return ResponseEntity.noContent().build();
    }
}
