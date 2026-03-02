package com.flexneon.backend.controller;

import com.flexneon.backend.dto.content.*;
import com.flexneon.backend.exception.InvalidFileException;
import com.flexneon.backend.exception.StorageException;
import com.flexneon.backend.service.ContentService;
import com.flexneon.backend.service.MinioService;
import com.flexneon.backend.service.PortfolioService;
import io.minio.GetObjectResponse;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/content")
@RequiredArgsConstructor
public class ContentController {

    private final PortfolioService portfolioService;
    private final ContentService contentService;
    private final MinioService minioService;

    // ========== PORTFOLIO ==========

    @GetMapping("/portfolio")
    public ResponseEntity<List<PortfolioItemResponse>> getActivePortfolioItems() {
        log.info("Fetching all active portfolio items");
        List<PortfolioItemResponse> items = portfolioService.getAllActive();
        log.debug("Retrieved {} active portfolio items", items.size());
        return ResponseEntity.ok(items);
    }

    // ========== FEATURES ==========

    @GetMapping("/features")
    public ResponseEntity<List<FeatureResponse>> getActiveFeatures() {
        log.info("Fetching all active features");
        List<FeatureResponse> features = contentService.getAllActiveFeatures();
        log.debug("Retrieved {} active features", features.size());
        return ResponseEntity.ok(features);
    }

    // ========== SHOWCASE ==========

    @GetMapping("/showcase")
    public ResponseEntity<List<ShowcaseItemResponse>> getActiveShowcaseItems() {
        log.info("Fetching all active showcase items");
        List<ShowcaseItemResponse> items = contentService.getAllActiveShowcaseItems();
        log.debug("Retrieved {} active showcase items", items.size());
        return ResponseEntity.ok(items);
    }

    // ========== STATS ==========

    @GetMapping("/stats")
    public ResponseEntity<List<StatResponse>> getStats() {
        return ResponseEntity.ok(contentService.getAllStats());
    }

    // ========== TEAM ==========

    @GetMapping("/team")
    public ResponseEntity<List<TeamMemberResponse>> getActiveTeamMembers() {
        return ResponseEntity.ok(contentService.getAllActiveTeamMembers());
    }

    // ========== COMPANY VALUES ==========

    @GetMapping("/values")
    public ResponseEntity<List<CompanyValueResponse>> getActiveCompanyValues() {
        return ResponseEntity.ok(contentService.getAllActiveCompanyValues());
    }

    // ========== STORY ==========

    @GetMapping("/story")
    public ResponseEntity<List<StorySectionResponse>> getActiveStorySections() {
        return ResponseEntity.ok(contentService.getAllActiveStorySections());
    }

    // ========== CONTACT ==========

    @GetMapping("/contact")
    public ResponseEntity<List<ContactInfoResponse>> getActiveContactInfo() {
        return ResponseEntity.ok(contentService.getAllActiveContactInfo());
    }

    // ========== FAQ ==========

    @GetMapping("/faq")
    public ResponseEntity<List<FAQResponse>> getActiveFAQs() {
        return ResponseEntity.ok(contentService.getAllActiveFAQs());
    }

    // ========== RENTAL PACKAGES ==========

    @GetMapping("/rental-packages")
    public ResponseEntity<List<RentalPackageResponse>> getActiveRentalPackages() {
        return ResponseEntity.ok(contentService.getAllActiveRentalPackages());
    }

    // ========== OCCASIONS ==========

    @GetMapping("/occasions")
    public ResponseEntity<List<OccasionResponse>> getActiveOccasions() {
        return ResponseEntity.ok(contentService.getAllActiveOccasions());
    }

    // ========== SITE SETTINGS ==========

    @GetMapping("/settings")
    public ResponseEntity<List<SiteSettingsResponse>> getAllSettings() {
        return ResponseEntity.ok(contentService.getAllSettings());
    }

    @GetMapping("/settings/{key}")
    public ResponseEntity<SiteSettingsResponse> getSettingByKey(@PathVariable String key) {
        return ResponseEntity.ok(contentService.getSettingByKey(key));
    }

    // ========== IMAGES ==========

    @GetMapping("/images/**")
    public ResponseEntity<InputStreamResource> getImage(HttpServletRequest request) {
        String requestUri = request.getRequestURI();
        String prefix = "/api/content/images/";
        int start = requestUri.indexOf(prefix);
        if (start < 0) {
            throw new InvalidFileException("Invalid image path");
        }

        String encodedPath = requestUri.substring(start + prefix.length());
        if (encodedPath.isBlank()) {
            throw new InvalidFileException("Image path is empty");
        }

        // Decode URL encoding
        String objectName = URLDecoder.decode(encodedPath, StandardCharsets.UTF_8);

        // Prevent path traversal attacks
        if (objectName.contains("..") || objectName.startsWith("/")) {
            throw new SecurityException("Invalid image path: path traversal detected");
        }

        // Normalize path and validate
        try {
            java.nio.file.Path normalizedPath = java.nio.file.Path.of(objectName).normalize();
            if (normalizedPath.startsWith("..") || normalizedPath.isAbsolute()) {
                throw new SecurityException("Invalid image path: path traversal detected");
            }
            objectName = normalizedPath.toString().replace("\\", "/");
        } catch (java.nio.file.InvalidPathException e) {
            throw new InvalidFileException("Invalid image path format");
        }

        try {
            String contentType = minioService.getImageContentType(objectName);
            GetObjectResponse object = minioService.getImage(objectName);

            MediaType mediaType = MediaType.APPLICATION_OCTET_STREAM;
            if (contentType != null && !contentType.isBlank()) {
                try {
                    mediaType = MediaType.parseMediaType(contentType);
                } catch (Exception e) {
                    log.warn("Invalid content type, using default");
                }
            }

            return ResponseEntity.ok()
                .contentType(mediaType)
                .body(new InputStreamResource(object));
        } catch (Exception e) {
            log.error("Failed to retrieve image", e);
            throw new StorageException("Failed to retrieve image", e);
        }
    }
}
