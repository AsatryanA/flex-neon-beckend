package com.flexneon.backend.service;

import com.flexneon.backend.dto.content.*;
import com.flexneon.backend.entity.*;
import com.flexneon.backend.repository.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class ContentService {

    private final FeatureRepository featureRepository;
    private final ShowcaseItemRepository showcaseItemRepository;
    private final StatRepository statRepository;
    private final TeamMemberRepository teamMemberRepository;
    private final CompanyValueRepository companyValueRepository;
    private final StorySectionRepository storySectionRepository;
    private final ContactInfoRepository contactInfoRepository;
    private final FAQRepository faqRepository;
    private final RentalPackageRepository rentalPackageRepository;
    private final OccasionRepository occasionRepository;
    private final SiteSettingsRepository siteSettingsRepository;

    // ========== FEATURES ==========

    public List<FeatureResponse> getAllActiveFeatures() {
        return featureRepository.findByActiveTrueOrderByDisplayOrderAsc().stream()
            .map(this::toFeatureResponse)
            .collect(Collectors.toList());
    }

    public List<FeatureResponse> getAllFeatures() {
        return featureRepository.findAllByOrderByDisplayOrderAsc().stream()
            .map(this::toFeatureResponse)
            .collect(Collectors.toList());
    }

    @Transactional
    public FeatureResponse createFeature(FeatureRequest request) {
        Feature feature = Feature.builder()
            .icon(request.getIcon())
            .title(request.getTitle())
            .description(request.getDescription())
            .displayOrder(request.getDisplayOrder() != null ? request.getDisplayOrder() : 0)
            .active(request.getActive() != null ? request.getActive() : true)
            .build();

        return toFeatureResponse(featureRepository.save(feature));
    }

    @Transactional
    public FeatureResponse updateFeature(Long id, FeatureRequest request) {
        Feature feature = featureRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Feature not found"));

        feature.setIcon(request.getIcon());
        feature.setTitle(request.getTitle());
        feature.setDescription(request.getDescription());
        if (request.getDisplayOrder() != null) {
            feature.setDisplayOrder(request.getDisplayOrder());
        }
        if (request.getActive() != null) {
            feature.setActive(request.getActive());
        }

        return toFeatureResponse(featureRepository.save(feature));
    }

    @Transactional
    public void deleteFeature(Long id) {
        featureRepository.deleteById(id);
    }

    private FeatureResponse toFeatureResponse(Feature feature) {
        return FeatureResponse.builder()
            .id(feature.getId())
            .icon(feature.getIcon())
            .title(feature.getTitle())
            .description(feature.getDescription())
            .displayOrder(feature.getDisplayOrder())
            .active(feature.getActive())
            .createdAt(feature.getCreatedAt())
            .updatedAt(feature.getUpdatedAt())
            .build();
    }

    // ========== SHOWCASE ITEMS ==========

    public List<ShowcaseItemResponse> getAllActiveShowcaseItems() {
        return showcaseItemRepository.findByActiveTrueOrderByDisplayOrderAsc().stream()
            .map(this::toShowcaseItemResponse)
            .collect(Collectors.toList());
    }

    public List<ShowcaseItemResponse> getAllShowcaseItems() {
        return showcaseItemRepository.findAllByOrderByDisplayOrderAsc().stream()
            .map(this::toShowcaseItemResponse)
            .collect(Collectors.toList());
    }

    @Transactional
    public ShowcaseItemResponse createShowcaseItem(ShowcaseItemRequest request) {
        ShowcaseItem item = ShowcaseItem.builder()
            .title(request.getTitle())
            .color(request.getColor())
            .displayOrder(request.getDisplayOrder() != null ? request.getDisplayOrder() : 0)
            .active(request.getActive() != null ? request.getActive() : true)
            .build();

        return toShowcaseItemResponse(showcaseItemRepository.save(item));
    }

    @Transactional
    public ShowcaseItemResponse updateShowcaseItem(Long id, ShowcaseItemRequest request) {
        ShowcaseItem item = showcaseItemRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Showcase item not found"));

        item.setTitle(request.getTitle());
        item.setColor(request.getColor());
        if (request.getDisplayOrder() != null) {
            item.setDisplayOrder(request.getDisplayOrder());
        }
        if (request.getActive() != null) {
            item.setActive(request.getActive());
        }

        return toShowcaseItemResponse(showcaseItemRepository.save(item));
    }

    @Transactional
    public void deleteShowcaseItem(Long id) {
        showcaseItemRepository.deleteById(id);
    }

    private ShowcaseItemResponse toShowcaseItemResponse(ShowcaseItem item) {
        return ShowcaseItemResponse.builder()
            .id(item.getId())
            .title(item.getTitle())
            .color(item.getColor())
            .displayOrder(item.getDisplayOrder())
            .active(item.getActive())
            .createdAt(item.getCreatedAt())
            .updatedAt(item.getUpdatedAt())
            .build();
    }

    // ========== STATS ==========

    public List<StatResponse> getAllStats() {
        return statRepository.findAllByOrderByDisplayOrderAsc().stream()
            .map(this::toStatResponse)
            .collect(Collectors.toList());
    }

    @Transactional
    public StatResponse createStat(StatRequest request) {
        Stat stat = Stat.builder()
            .number(request.getNumber())
            .label(request.getLabel())
            .displayOrder(request.getDisplayOrder() != null ? request.getDisplayOrder() : 0)
            .active(request.getActive() != null ? request.getActive() : true)
            .build();

        return toStatResponse(statRepository.save(stat));
    }

    @Transactional
    public StatResponse updateStat(Long id, StatRequest request) {
        Stat stat = statRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Stat not found"));

        stat.setNumber(request.getNumber());
        stat.setLabel(request.getLabel());
        if (request.getDisplayOrder() != null) {
            stat.setDisplayOrder(request.getDisplayOrder());
        }
        if (request.getActive() != null) {
            stat.setActive(request.getActive());
        }

        return toStatResponse(statRepository.save(stat));
    }

    @Transactional
    public void deleteStat(Long id) {
        statRepository.deleteById(id);
    }

    private StatResponse toStatResponse(Stat stat) {
        return StatResponse.builder()
            .id(stat.getId())
            .number(stat.getNumber())
            .label(stat.getLabel())
            .displayOrder(stat.getDisplayOrder())
            .active(stat.getActive())
            .createdAt(stat.getCreatedAt())
            .updatedAt(stat.getUpdatedAt())
            .build();
    }

    // ========== TEAM MEMBERS ==========

    public List<TeamMemberResponse> getAllActiveTeamMembers() {
        return teamMemberRepository.findByActiveTrueOrderByDisplayOrderAsc().stream()
            .map(this::toTeamMemberResponse)
            .collect(Collectors.toList());
    }

    public List<TeamMemberResponse> getAllTeamMembers() {
        return teamMemberRepository.findAllByOrderByDisplayOrderAsc().stream()
            .map(this::toTeamMemberResponse)
            .collect(Collectors.toList());
    }

    @Transactional
    public TeamMemberResponse createTeamMember(TeamMemberRequest request) {
        TeamMember member = TeamMember.builder()
            .name(request.getName())
            .role(request.getRole())
            .emoji(request.getEmoji())
            .displayOrder(request.getDisplayOrder() != null ? request.getDisplayOrder() : 0)
            .active(request.getActive() != null ? request.getActive() : true)
            .build();

        return toTeamMemberResponse(teamMemberRepository.save(member));
    }

    @Transactional
    public TeamMemberResponse updateTeamMember(Long id, TeamMemberRequest request) {
        TeamMember member = teamMemberRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Team member not found"));

        member.setName(request.getName());
        member.setRole(request.getRole());
        member.setEmoji(request.getEmoji());
        if (request.getDisplayOrder() != null) {
            member.setDisplayOrder(request.getDisplayOrder());
        }
        if (request.getActive() != null) {
            member.setActive(request.getActive());
        }

        return toTeamMemberResponse(teamMemberRepository.save(member));
    }

    @Transactional
    public void deleteTeamMember(Long id) {
        teamMemberRepository.deleteById(id);
    }

    private TeamMemberResponse toTeamMemberResponse(TeamMember member) {
        return TeamMemberResponse.builder()
            .id(member.getId())
            .name(member.getName())
            .role(member.getRole())
            .emoji(member.getEmoji())
            .displayOrder(member.getDisplayOrder())
            .active(member.getActive())
            .createdAt(member.getCreatedAt())
            .updatedAt(member.getUpdatedAt())
            .build();
    }

    // ========== COMPANY VALUES ==========

    public List<CompanyValueResponse> getAllActiveCompanyValues() {
        return companyValueRepository.findByActiveTrueOrderByDisplayOrderAsc().stream()
            .map(this::toCompanyValueResponse)
            .collect(Collectors.toList());
    }

    public List<CompanyValueResponse> getAllCompanyValues() {
        return companyValueRepository.findAllByOrderByDisplayOrderAsc().stream()
            .map(this::toCompanyValueResponse)
            .collect(Collectors.toList());
    }

    @Transactional
    public CompanyValueResponse createCompanyValue(CompanyValueRequest request) {
        CompanyValue value = CompanyValue.builder()
            .icon(request.getIcon())
            .title(request.getTitle())
            .description(request.getDescription())
            .displayOrder(request.getDisplayOrder() != null ? request.getDisplayOrder() : 0)
            .active(request.getActive() != null ? request.getActive() : true)
            .build();

        return toCompanyValueResponse(companyValueRepository.save(value));
    }

    @Transactional
    public CompanyValueResponse updateCompanyValue(Long id, CompanyValueRequest request) {
        CompanyValue value = companyValueRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Company value not found"));

        value.setIcon(request.getIcon());
        value.setTitle(request.getTitle());
        value.setDescription(request.getDescription());
        if (request.getDisplayOrder() != null) {
            value.setDisplayOrder(request.getDisplayOrder());
        }
        if (request.getActive() != null) {
            value.setActive(request.getActive());
        }

        return toCompanyValueResponse(companyValueRepository.save(value));
    }

    @Transactional
    public void deleteCompanyValue(Long id) {
        companyValueRepository.deleteById(id);
    }

    private CompanyValueResponse toCompanyValueResponse(CompanyValue value) {
        return CompanyValueResponse.builder()
            .id(value.getId())
            .icon(value.getIcon())
            .title(value.getTitle())
            .description(value.getDescription())
            .displayOrder(value.getDisplayOrder())
            .active(value.getActive())
            .createdAt(value.getCreatedAt())
            .updatedAt(value.getUpdatedAt())
            .build();
    }

    // ========== STORY SECTIONS ==========

    public List<StorySectionResponse> getAllActiveStorySections() {
        return storySectionRepository.findByActiveTrueOrderByDisplayOrderAsc().stream()
            .map(this::toStorySectionResponse)
            .collect(Collectors.toList());
    }

    public List<StorySectionResponse> getAllStorySections() {
        return storySectionRepository.findAllByOrderByDisplayOrderAsc().stream()
            .map(this::toStorySectionResponse)
            .collect(Collectors.toList());
    }

    @Transactional
    public StorySectionResponse createStorySection(StorySectionRequest request) {
        StorySection section = StorySection.builder()
            .content(request.getContent())
            .displayOrder(request.getDisplayOrder() != null ? request.getDisplayOrder() : 0)
            .active(request.getActive() != null ? request.getActive() : true)
            .build();

        return toStorySectionResponse(storySectionRepository.save(section));
    }

    @Transactional
    public StorySectionResponse updateStorySection(Long id, StorySectionRequest request) {
        StorySection section = storySectionRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Story section not found"));

        section.setContent(request.getContent());
        if (request.getDisplayOrder() != null) {
            section.setDisplayOrder(request.getDisplayOrder());
        }
        if (request.getActive() != null) {
            section.setActive(request.getActive());
        }

        return toStorySectionResponse(storySectionRepository.save(section));
    }

    @Transactional
    public void deleteStorySection(Long id) {
        storySectionRepository.deleteById(id);
    }

    private StorySectionResponse toStorySectionResponse(StorySection section) {
        return StorySectionResponse.builder()
            .id(section.getId())
            .content(section.getContent())
            .displayOrder(section.getDisplayOrder())
            .active(section.getActive())
            .createdAt(section.getCreatedAt())
            .updatedAt(section.getUpdatedAt())
            .build();
    }

    // ========== CONTACT INFO ==========

    public List<ContactInfoResponse> getAllActiveContactInfo() {
        return contactInfoRepository.findByActiveTrueOrderByDisplayOrderAsc().stream()
            .map(this::toContactInfoResponse)
            .collect(Collectors.toList());
    }

    public List<ContactInfoResponse> getAllContactInfo() {
        return contactInfoRepository.findAllByOrderByDisplayOrderAsc().stream()
            .map(this::toContactInfoResponse)
            .collect(Collectors.toList());
    }

    @Transactional
    public ContactInfoResponse createContactInfo(ContactInfoRequest request) {
        ContactInfo info = ContactInfo.builder()
            .icon(request.getIcon())
            .title(request.getTitle())
            .info(request.getInfo())
            .link(request.getLink())
            .displayOrder(request.getDisplayOrder() != null ? request.getDisplayOrder() : 0)
            .active(request.getActive() != null ? request.getActive() : true)
            .build();

        return toContactInfoResponse(contactInfoRepository.save(info));
    }

    @Transactional
    public ContactInfoResponse updateContactInfo(Long id, ContactInfoRequest request) {
        ContactInfo info = contactInfoRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Contact info not found"));

        info.setIcon(request.getIcon());
        info.setTitle(request.getTitle());
        info.setInfo(request.getInfo());
        info.setLink(request.getLink());
        if (request.getDisplayOrder() != null) {
            info.setDisplayOrder(request.getDisplayOrder());
        }
        if (request.getActive() != null) {
            info.setActive(request.getActive());
        }

        return toContactInfoResponse(contactInfoRepository.save(info));
    }

    @Transactional
    public void deleteContactInfo(Long id) {
        contactInfoRepository.deleteById(id);
    }

    private ContactInfoResponse toContactInfoResponse(ContactInfo info) {
        return ContactInfoResponse.builder()
            .id(info.getId())
            .icon(info.getIcon())
            .title(info.getTitle())
            .info(info.getInfo())
            .link(info.getLink())
            .displayOrder(info.getDisplayOrder())
            .active(info.getActive())
            .createdAt(info.getCreatedAt())
            .updatedAt(info.getUpdatedAt())
            .build();
    }

    // ========== FAQs ==========

    public List<FAQResponse> getAllActiveFAQs() {
        return faqRepository.findByActiveTrueOrderByDisplayOrderAsc().stream()
            .map(this::toFAQResponse)
            .collect(Collectors.toList());
    }

    public List<FAQResponse> getAllFAQs() {
        return faqRepository.findAllByOrderByDisplayOrderAsc().stream()
            .map(this::toFAQResponse)
            .collect(Collectors.toList());
    }

    @Transactional
    public FAQResponse createFAQ(FAQRequest request) {
        FAQ faq = FAQ.builder()
            .question(request.getQuestion())
            .answer(request.getAnswer())
            .displayOrder(request.getDisplayOrder() != null ? request.getDisplayOrder() : 0)
            .active(request.getActive() != null ? request.getActive() : true)
            .build();

        return toFAQResponse(faqRepository.save(faq));
    }

    @Transactional
    public FAQResponse updateFAQ(Long id, FAQRequest request) {
        FAQ faq = faqRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("FAQ not found"));

        faq.setQuestion(request.getQuestion());
        faq.setAnswer(request.getAnswer());
        if (request.getDisplayOrder() != null) {
            faq.setDisplayOrder(request.getDisplayOrder());
        }
        if (request.getActive() != null) {
            faq.setActive(request.getActive());
        }

        return toFAQResponse(faqRepository.save(faq));
    }

    @Transactional
    public void deleteFAQ(Long id) {
        faqRepository.deleteById(id);
    }

    private FAQResponse toFAQResponse(FAQ faq) {
        return FAQResponse.builder()
            .id(faq.getId())
            .question(faq.getQuestion())
            .answer(faq.getAnswer())
            .displayOrder(faq.getDisplayOrder())
            .active(faq.getActive())
            .createdAt(faq.getCreatedAt())
            .updatedAt(faq.getUpdatedAt())
            .build();
    }

    // ========== RENTAL PACKAGES ==========

    public List<RentalPackageResponse> getAllActiveRentalPackages() {
        return rentalPackageRepository.findByActiveTrueOrderByDisplayOrderAsc().stream()
            .map(this::toRentalPackageResponse)
            .collect(Collectors.toList());
    }

    public List<RentalPackageResponse> getAllRentalPackages() {
        return rentalPackageRepository.findAllByOrderByDisplayOrderAsc().stream()
            .map(this::toRentalPackageResponse)
            .collect(Collectors.toList());
    }

    @Transactional
    public RentalPackageResponse createRentalPackage(RentalPackageRequest request) {
        RentalPackage pkg = RentalPackage.builder()
            .name(request.getName())
            .price(request.getPrice())
            .duration(request.getDuration())
            .features(normalizeFeatures(request.getFeatures()))
            .color(request.getColor())
            .popular(request.getPopular() != null ? request.getPopular() : false)
            .displayOrder(request.getDisplayOrder() != null ? request.getDisplayOrder() : 0)
            .active(request.getActive() != null ? request.getActive() : true)
            .build();

        return toRentalPackageResponse(rentalPackageRepository.save(pkg));
    }

    @Transactional
    public RentalPackageResponse updateRentalPackage(Long id, RentalPackageRequest request) {
        RentalPackage pkg = rentalPackageRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Rental package not found"));

        pkg.setName(request.getName());
        pkg.setPrice(request.getPrice());
        pkg.setDuration(request.getDuration());
        pkg.setFeatures(normalizeFeatures(request.getFeatures()));
        pkg.setColor(request.getColor());
        if (request.getPopular() != null) {
            pkg.setPopular(request.getPopular());
        }
        if (request.getDisplayOrder() != null) {
            pkg.setDisplayOrder(request.getDisplayOrder());
        }
        if (request.getActive() != null) {
            pkg.setActive(request.getActive());
        }

        return toRentalPackageResponse(rentalPackageRepository.save(pkg));
    }

    @Transactional
    public void deleteRentalPackage(Long id) {
        rentalPackageRepository.deleteById(id);
    }

    private RentalPackageResponse toRentalPackageResponse(RentalPackage pkg) {
        return RentalPackageResponse.builder()
            .id(pkg.getId())
            .name(pkg.getName())
            .price(pkg.getPrice())
            .duration(pkg.getDuration())
            .features(pkg.getFeatures())
            .color(pkg.getColor())
            .popular(pkg.getPopular())
            .displayOrder(pkg.getDisplayOrder())
            .active(pkg.getActive())
            .createdAt(pkg.getCreatedAt())
            .updatedAt(pkg.getUpdatedAt())
            .build();
    }

    private String normalizeFeatures(Object rawFeatures) {
        if (rawFeatures == null) {
            return "";
        }
        if (rawFeatures instanceof String featuresString) {
            return featuresString;
        }
        if (rawFeatures instanceof List<?> featuresList) {
            return featuresList.stream()
                .map(String::valueOf)
                .map(String::trim)
                .filter(value -> !value.isEmpty())
                .collect(Collectors.joining("\n"));
        }
        return String.valueOf(rawFeatures);
    }

    // ========== OCCASIONS ==========

    public List<OccasionResponse> getAllActiveOccasions() {
        return occasionRepository.findByActiveTrueOrderByDisplayOrderAsc().stream()
            .map(this::toOccasionResponse)
            .collect(Collectors.toList());
    }

    public List<OccasionResponse> getAllOccasions() {
        return occasionRepository.findAllByOrderByDisplayOrderAsc().stream()
            .map(this::toOccasionResponse)
            .collect(Collectors.toList());
    }

    @Transactional
    public OccasionResponse createOccasion(OccasionRequest request) {
        Occasion occasion = Occasion.builder()
            .icon(request.getIcon())
            .name(request.getName())
            .description(request.getDescription())
            .displayOrder(request.getDisplayOrder() != null ? request.getDisplayOrder() : 0)
            .active(request.getActive() != null ? request.getActive() : true)
            .build();

        return toOccasionResponse(occasionRepository.save(occasion));
    }

    @Transactional
    public OccasionResponse updateOccasion(Long id, OccasionRequest request) {
        Occasion occasion = occasionRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Occasion not found"));

        occasion.setIcon(request.getIcon());
        occasion.setName(request.getName());
        occasion.setDescription(request.getDescription());
        if (request.getDisplayOrder() != null) {
            occasion.setDisplayOrder(request.getDisplayOrder());
        }
        if (request.getActive() != null) {
            occasion.setActive(request.getActive());
        }

        return toOccasionResponse(occasionRepository.save(occasion));
    }

    @Transactional
    public void deleteOccasion(Long id) {
        occasionRepository.deleteById(id);
    }

    private OccasionResponse toOccasionResponse(Occasion occasion) {
        return OccasionResponse.builder()
            .id(occasion.getId())
            .icon(occasion.getIcon())
            .name(occasion.getName())
            .description(occasion.getDescription())
            .displayOrder(occasion.getDisplayOrder())
            .active(occasion.getActive())
            .createdAt(occasion.getCreatedAt())
            .updatedAt(occasion.getUpdatedAt())
            .build();
    }

    // ========== SITE SETTINGS ==========

    public List<SiteSettingsResponse> getAllSettings() {
        return siteSettingsRepository.findAll().stream()
            .map(this::toSiteSettingsResponse)
            .collect(Collectors.toList());
    }

    public SiteSettingsResponse getSettingById(Long id) {
        SiteSettings setting = siteSettingsRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Setting not found"));
        return toSiteSettingsResponse(setting);
    }

    public SiteSettingsResponse getSettingByKey(String key) {
        SiteSettings setting = siteSettingsRepository.findByKey(key)
            .orElseThrow(() -> new RuntimeException("Setting not found"));
        return toSiteSettingsResponse(setting);
    }

    @Transactional
    public SiteSettingsResponse createSetting(SiteSettingsRequest request) {
        SiteSettings setting = SiteSettings.builder()
            .key(request.getKey())
            .value(request.getValue())
            .type(resolveSettingType(request.getType()))
            .build();

        return toSiteSettingsResponse(siteSettingsRepository.save(setting));
    }

    @Transactional
    public SiteSettingsResponse updateSetting(Long id, SiteSettingsRequest request) {
        SiteSettings setting = siteSettingsRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Setting not found"));

        setting.setKey(request.getKey());
        setting.setValue(request.getValue());
        setting.setType(resolveSettingType(request.getType()));

        return toSiteSettingsResponse(siteSettingsRepository.save(setting));
    }

    @Transactional
    public void deleteSetting(Long id) {
        siteSettingsRepository.deleteById(id);
    }

    private SiteSettingsResponse toSiteSettingsResponse(SiteSettings setting) {
        return SiteSettingsResponse.builder()
            .id(setting.getId())
            .key(setting.getKey())
            .value(setting.getValue())
            .type(setting.getType())
            .createdAt(setting.getCreatedAt())
            .updatedAt(setting.getUpdatedAt())
            .build();
    }

    private SiteSettings.SettingType resolveSettingType(SiteSettings.SettingType type) {
        return type != null ? type : SiteSettings.SettingType.STRING;
    }
}
