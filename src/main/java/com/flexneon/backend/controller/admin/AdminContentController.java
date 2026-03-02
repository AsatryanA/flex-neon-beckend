package com.flexneon.backend.controller.admin;

import com.flexneon.backend.dto.content.*;
import com.flexneon.backend.service.ContentService;
import com.flexneon.backend.service.PortfolioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
public class AdminContentController {

    private final PortfolioService portfolioService;
    private final ContentService contentService;

    // ========== PORTFOLIO ==========

    @GetMapping("/portfolio")
    public ResponseEntity<List<PortfolioItemResponse>> getAllPortfolioItems() {
        return ResponseEntity.ok(portfolioService.getAll());
    }

    @PostMapping("/portfolio")
    public ResponseEntity<PortfolioItemResponse> createPortfolioItem(
        @Valid @RequestBody PortfolioItemRequest request
    ) {
        log.info("Admin creating portfolio item: {}", request.getTitle());
        PortfolioItemResponse response = portfolioService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/portfolio/{id}")
    public ResponseEntity<PortfolioItemResponse> updatePortfolioItem(
        @PathVariable Long id,
        @Valid @RequestBody PortfolioItemRequest request
    ) {
        log.info("Admin updating portfolio item with ID: {}", id);
        PortfolioItemResponse response = portfolioService.update(id, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/portfolio/{id}")
    public ResponseEntity<Void> deletePortfolioItem(@PathVariable Long id) {
        log.info("Admin deleting portfolio item with ID: {}", id);
        portfolioService.delete(id);
        return ResponseEntity.noContent().build();
    }

    // ========== FEATURES ==========

    @GetMapping("/features")
    public ResponseEntity<List<FeatureResponse>> getAllFeatures() {
        return ResponseEntity.ok(contentService.getAllFeatures());
    }

    @PostMapping("/features")
    public ResponseEntity<FeatureResponse> createFeature(
        @Valid @RequestBody FeatureRequest request
    ) {
        log.info("Admin creating feature: {}", request.getTitle());
        FeatureResponse response = contentService.createFeature(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/features/{id}")
    public ResponseEntity<FeatureResponse> updateFeature(
        @PathVariable Long id,
        @Valid @RequestBody FeatureRequest request
    ) {
        log.info("Admin updating feature with ID: {}", id);
        FeatureResponse response = contentService.updateFeature(id, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/features/{id}")
    public ResponseEntity<Void> deleteFeature(@PathVariable Long id) {
        log.info("Admin deleting feature with ID: {}", id);
        contentService.deleteFeature(id);
        return ResponseEntity.noContent().build();
    }

    // ========== SHOWCASE ==========

    @GetMapping("/showcase")
    public ResponseEntity<List<ShowcaseItemResponse>> getAllShowcaseItems() {
        return ResponseEntity.ok(contentService.getAllShowcaseItems());
    }

    @PostMapping("/showcase")
    public ResponseEntity<ShowcaseItemResponse> createShowcaseItem(
        @Valid @RequestBody ShowcaseItemRequest request
    ) {
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(contentService.createShowcaseItem(request));
    }

    @PutMapping("/showcase/{id}")
    public ResponseEntity<ShowcaseItemResponse> updateShowcaseItem(
        @PathVariable Long id,
        @Valid @RequestBody ShowcaseItemRequest request
    ) {
        return ResponseEntity.ok(contentService.updateShowcaseItem(id, request));
    }

    @DeleteMapping("/showcase/{id}")
    public ResponseEntity<Void> deleteShowcaseItem(@PathVariable Long id) {
        contentService.deleteShowcaseItem(id);
        return ResponseEntity.noContent().build();
    }

    // ========== STATS ==========

    @GetMapping("/stats")
    public ResponseEntity<List<StatResponse>> getAllStats() {
        return ResponseEntity.ok(contentService.getAllStats());
    }

    @PostMapping("/stats")
    public ResponseEntity<StatResponse> createStat(
        @Valid @RequestBody StatRequest request
    ) {
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(contentService.createStat(request));
    }

    @PutMapping("/stats/{id}")
    public ResponseEntity<StatResponse> updateStat(
        @PathVariable Long id,
        @Valid @RequestBody StatRequest request
    ) {
        return ResponseEntity.ok(contentService.updateStat(id, request));
    }

    @DeleteMapping("/stats/{id}")
    public ResponseEntity<Void> deleteStat(@PathVariable Long id) {
        contentService.deleteStat(id);
        return ResponseEntity.noContent().build();
    }

    // ========== TEAM ==========

    @GetMapping("/team")
    public ResponseEntity<List<TeamMemberResponse>> getAllTeamMembers() {
        return ResponseEntity.ok(contentService.getAllTeamMembers());
    }

    @PostMapping("/team")
    public ResponseEntity<TeamMemberResponse> createTeamMember(
        @Valid @RequestBody TeamMemberRequest request
    ) {
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(contentService.createTeamMember(request));
    }

    @PutMapping("/team/{id}")
    public ResponseEntity<TeamMemberResponse> updateTeamMember(
        @PathVariable Long id,
        @Valid @RequestBody TeamMemberRequest request
    ) {
        return ResponseEntity.ok(contentService.updateTeamMember(id, request));
    }

    @DeleteMapping("/team/{id}")
    public ResponseEntity<Void> deleteTeamMember(@PathVariable Long id) {
        contentService.deleteTeamMember(id);
        return ResponseEntity.noContent().build();
    }

    // ========== COMPANY VALUES ==========

    @GetMapping("/values")
    public ResponseEntity<List<CompanyValueResponse>> getAllCompanyValues() {
        return ResponseEntity.ok(contentService.getAllCompanyValues());
    }

    @PostMapping("/values")
    public ResponseEntity<CompanyValueResponse> createCompanyValue(
        @Valid @RequestBody CompanyValueRequest request
    ) {
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(contentService.createCompanyValue(request));
    }

    @PutMapping("/values/{id}")
    public ResponseEntity<CompanyValueResponse> updateCompanyValue(
        @PathVariable Long id,
        @Valid @RequestBody CompanyValueRequest request
    ) {
        return ResponseEntity.ok(contentService.updateCompanyValue(id, request));
    }

    @DeleteMapping("/values/{id}")
    public ResponseEntity<Void> deleteCompanyValue(@PathVariable Long id) {
        contentService.deleteCompanyValue(id);
        return ResponseEntity.noContent().build();
    }

    // ========== STORY ==========

    @GetMapping("/story")
    public ResponseEntity<List<StorySectionResponse>> getAllStorySections() {
        return ResponseEntity.ok(contentService.getAllStorySections());
    }

    @PostMapping("/story")
    public ResponseEntity<StorySectionResponse> createStorySection(
        @Valid @RequestBody StorySectionRequest request
    ) {
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(contentService.createStorySection(request));
    }

    @PutMapping("/story/{id}")
    public ResponseEntity<StorySectionResponse> updateStorySection(
        @PathVariable Long id,
        @Valid @RequestBody StorySectionRequest request
    ) {
        return ResponseEntity.ok(contentService.updateStorySection(id, request));
    }

    @DeleteMapping("/story/{id}")
    public ResponseEntity<Void> deleteStorySection(@PathVariable Long id) {
        contentService.deleteStorySection(id);
        return ResponseEntity.noContent().build();
    }

    // ========== CONTACT ==========

    @GetMapping("/contact")
    public ResponseEntity<List<ContactInfoResponse>> getAllContactInfo() {
        return ResponseEntity.ok(contentService.getAllContactInfo());
    }

    @PostMapping("/contact")
    public ResponseEntity<ContactInfoResponse> createContactInfo(
        @Valid @RequestBody ContactInfoRequest request
    ) {
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(contentService.createContactInfo(request));
    }

    @PutMapping("/contact/{id}")
    public ResponseEntity<ContactInfoResponse> updateContactInfo(
        @PathVariable Long id,
        @Valid @RequestBody ContactInfoRequest request
    ) {
        return ResponseEntity.ok(contentService.updateContactInfo(id, request));
    }

    @DeleteMapping("/contact/{id}")
    public ResponseEntity<Void> deleteContactInfo(@PathVariable Long id) {
        contentService.deleteContactInfo(id);
        return ResponseEntity.noContent().build();
    }

    // ========== FAQ ==========

    @GetMapping("/faq")
    public ResponseEntity<List<FAQResponse>> getAllFAQs() {
        return ResponseEntity.ok(contentService.getAllFAQs());
    }

    @PostMapping("/faq")
    public ResponseEntity<FAQResponse> createFAQ(
        @Valid @RequestBody FAQRequest request
    ) {
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(contentService.createFAQ(request));
    }

    @PutMapping("/faq/{id}")
    public ResponseEntity<FAQResponse> updateFAQ(
        @PathVariable Long id,
        @Valid @RequestBody FAQRequest request
    ) {
        return ResponseEntity.ok(contentService.updateFAQ(id, request));
    }

    @DeleteMapping("/faq/{id}")
    public ResponseEntity<Void> deleteFAQ(@PathVariable Long id) {
        contentService.deleteFAQ(id);
        return ResponseEntity.noContent().build();
    }

    // ========== RENTAL PACKAGES ==========

    @GetMapping("/rental-packages")
    public ResponseEntity<List<RentalPackageResponse>> getAllRentalPackages() {
        return ResponseEntity.ok(contentService.getAllRentalPackages());
    }

    @PostMapping("/rental-packages")
    public ResponseEntity<RentalPackageResponse> createRentalPackage(
        @Valid @RequestBody RentalPackageRequest request
    ) {
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(contentService.createRentalPackage(request));
    }

    @PutMapping("/rental-packages/{id}")
    public ResponseEntity<RentalPackageResponse> updateRentalPackage(
        @PathVariable Long id,
        @Valid @RequestBody RentalPackageRequest request
    ) {
        return ResponseEntity.ok(contentService.updateRentalPackage(id, request));
    }

    @DeleteMapping("/rental-packages/{id}")
    public ResponseEntity<Void> deleteRentalPackage(@PathVariable Long id) {
        contentService.deleteRentalPackage(id);
        return ResponseEntity.noContent().build();
    }

    // ========== OCCASIONS ==========

    @GetMapping("/occasions")
    public ResponseEntity<List<OccasionResponse>> getAllOccasions() {
        return ResponseEntity.ok(contentService.getAllOccasions());
    }

    @PostMapping("/occasions")
    public ResponseEntity<OccasionResponse> createOccasion(
        @Valid @RequestBody OccasionRequest request
    ) {
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(contentService.createOccasion(request));
    }

    @PutMapping("/occasions/{id}")
    public ResponseEntity<OccasionResponse> updateOccasion(
        @PathVariable Long id,
        @Valid @RequestBody OccasionRequest request
    ) {
        return ResponseEntity.ok(contentService.updateOccasion(id, request));
    }

    @DeleteMapping("/occasions/{id}")
    public ResponseEntity<Void> deleteOccasion(@PathVariable Long id) {
        contentService.deleteOccasion(id);
        return ResponseEntity.noContent().build();
    }

    // ========== SITE SETTINGS ==========

    @GetMapping("/settings")
    public ResponseEntity<List<SiteSettingsResponse>> getAllSettings() {
        return ResponseEntity.ok(contentService.getAllSettings());
    }

    @GetMapping("/settings/{id}")
    public ResponseEntity<SiteSettingsResponse> getSettingById(@PathVariable Long id) {
        return ResponseEntity.ok(contentService.getSettingById(id));
    }

    @PostMapping("/settings")
    public ResponseEntity<SiteSettingsResponse> createSetting(
        @Valid @RequestBody SiteSettingsRequest request
    ) {
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(contentService.createSetting(request));
    }

    @PutMapping("/settings/{id}")
    public ResponseEntity<SiteSettingsResponse> updateSetting(
        @PathVariable Long id,
        @Valid @RequestBody SiteSettingsRequest request
    ) {
        return ResponseEntity.ok(contentService.updateSetting(id, request));
    }

    @DeleteMapping("/settings/{id}")
    public ResponseEntity<Void> deleteSetting(@PathVariable Long id) {
        contentService.deleteSetting(id);
        return ResponseEntity.noContent().build();
    }
}
