package com.flexneon.backend.config;

import com.flexneon.backend.entity.*;
import com.flexneon.backend.repository.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
@Profile({"dev", "local"})  // Only run in development/local environments
public class DataSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final FeatureRepository featureRepository;
    private final ShowcaseItemRepository showcaseItemRepository;
    private final PortfolioItemRepository portfolioItemRepository;
    private final TeamMemberRepository teamMemberRepository;
    private final CompanyValueRepository companyValueRepository;
    private final StatRepository statRepository;
    private final ContactInfoRepository contactInfoRepository;
    private final FAQRepository faqRepository;
    private final RentalPackageRepository rentalPackageRepository;
    private final OccasionRepository occasionRepository;
    private final SiteSettingsRepository siteSettingsRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        log.info("Starting database seeding...");

        // Always try to create admin user if it doesn't exist
        if (!userRepository.existsByEmail("admin@flexneon.com")) {
            seedAdminUser();
        } else {
            log.info("Admin user already exists, skipping...");
        }

        if (featureRepository.count() == 0) {
            seedFeatures();
        }

        if (showcaseItemRepository.count() == 0) {
            seedShowcaseItems();
        }

        if (portfolioItemRepository.count() == 0) {
            seedPortfolioItems();
        }

        if (teamMemberRepository.count() == 0) {
            seedTeamMembers();
        }

        if (companyValueRepository.count() == 0) {
            seedCompanyValues();
        }

        if (statRepository.count() == 0) {
            seedStats();
        }

        if (contactInfoRepository.count() == 0) {
            seedContactInfo();
        }

        if (faqRepository.count() == 0) {
            seedFAQs();
        }

        if (rentalPackageRepository.count() == 0) {
            seedRentalPackages();
        }

        if (occasionRepository.count() == 0) {
            seedOccasions();
        }

        if (siteSettingsRepository.count() == 0) {
            seedSiteSettings();
        }

        log.info("Database seeding completed!");
    }

    private void seedAdminUser() {
        try {
            // Generate a random secure password for initial admin account
            // In production, this should be set via environment variable
            String initialPassword = System.getenv("INITIAL_ADMIN_PASSWORD");
            if (initialPassword == null || initialPassword.isBlank()) {
                initialPassword = "Admin123!@#";  // Default for dev/local only
            }

            User admin = User.builder()
                .email("admin@flexneon.com")
                .password(passwordEncoder.encode(initialPassword))
                .name("Admin User")
                .provider(AuthProvider.LOCAL)
                .role("ADMIN")
                .build();

            userRepository.save(admin);
            log.info("✅ Admin user created successfully!");
            log.info("   Email: admin@flexneon.com");
            log.warn("⚠️  IMPORTANT: Change the default admin password immediately after first login!");
        } catch (Exception e) {
            log.error("❌ Failed to create admin user: {}", e.getMessage());
        }
    }

    private void seedFeatures() {
        Feature[] features = {
            Feature.builder().icon("✨").title("Custom Designs")
                .description("Create your unique neon sign with our easy-to-use design tool. Any text, any color, any size.")
                .displayOrder(0).active(true).build(),
            Feature.builder().icon("🎨").title("Professional Quality")
                .description("Handcrafted by expert artisans using premium LED neon technology that lasts for years.")
                .displayOrder(1).active(true).build(),
            Feature.builder().icon("🚚").title("Fast Delivery")
                .description("Quick turnaround times with secure shipping. Get your custom neon sign in 2-3 weeks.")
                .displayOrder(2).active(true).build(),
            Feature.builder().icon("💰").title("Rent Options")
                .description("Perfect for events, parties, and weddings. Rent stunning neon signs at affordable rates.")
                .displayOrder(3).active(true).build()
        };

        for (Feature feature : features) {
            featureRepository.save(feature);
        }
        log.info("Seeded {} features", features.length);
    }

    private void seedShowcaseItems() {
        ShowcaseItem[] items = {
            ShowcaseItem.builder().title("Good Vibes Only").color("pink").displayOrder(0).active(true).build(),
            ShowcaseItem.builder().title("Hello Beautiful").color("blue").displayOrder(1).active(true).build(),
            ShowcaseItem.builder().title("Dream Big").color("purple").displayOrder(2).active(true).build(),
            ShowcaseItem.builder().title("Let's Party").color("green").displayOrder(3).active(true).build()
        };

        for (ShowcaseItem item : items) {
            showcaseItemRepository.save(item);
        }
        log.info("Seeded {} showcase items", items.length);
    }

    private void seedPortfolioItems() {
        PortfolioItem[] items = {
            PortfolioItem.builder().title("Love is All You Need")
                .category(Category.QUOTES).color("#FF1493")
                .imageUrl("https://images.unsplash.com/photo-1516975080664-ed2fc6a32937")
                .displayOrder(0).active(true).build(),
            PortfolioItem.builder().title("Good Vibes Only")
                .category(Category.QUOTES).color("#00CED1")
                .imageUrl("https://images.unsplash.com/photo-1513506003901-1e6a229e2d15")
                .displayOrder(1).active(true).build(),
            PortfolioItem.builder().title("Open 24/7")
                .category(Category.BUSINESS).color("#FF6B35")
                .imageUrl("https://images.unsplash.com/photo-1541781774459-bb2af2f05b55")
                .displayOrder(2).active(true).build(),
            PortfolioItem.builder().title("Bar & Lounge")
                .category(Category.BUSINESS).color("#9D4EDD")
                .imageUrl("https://images.unsplash.com/photo-1599751449425-3de2f69ac042")
                .displayOrder(3).active(true).build(),
            PortfolioItem.builder().title("Mr & Mrs")
                .category(Category.WEDDING).color("#FFB6C1")
                .imageUrl("https://images.unsplash.com/photo-1519741497674-611481863552")
                .displayOrder(4).active(true).build(),
            PortfolioItem.builder().title("Happily Ever After")
                .category(Category.WEDDING).color("#DDA0DD")
                .imageUrl("https://images.unsplash.com/photo-1464366400600-7168b8af9bc3")
                .displayOrder(5).active(true).build()
        };

        for (PortfolioItem item : items) {
            portfolioItemRepository.save(item);
        }
        log.info("Seeded {} portfolio items", items.length);
    }

    private void seedTeamMembers() {
        TeamMember[] members = {
            TeamMember.builder().name("Sarah Johnson").role("Founder & Lead Designer").emoji("👩‍🎨").displayOrder(0).active(true).build(),
            TeamMember.builder().name("Mike Chen").role("Master Craftsman").emoji("🔧").displayOrder(1).active(true).build(),
            TeamMember.builder().name("Emma Davis").role("Customer Success").emoji("💬").displayOrder(2).active(true).build(),
            TeamMember.builder().name("Alex Martinez").role("Installation Expert").emoji("⚡").displayOrder(3).active(true).build()
        };

        for (TeamMember member : members) {
            teamMemberRepository.save(member);
        }
        log.info("Seeded {} team members", members.length);
    }

    private void seedCompanyValues() {
        CompanyValue[] values = {
            CompanyValue.builder().icon("🎯").title("Quality First")
                .description("We never compromise on quality. Every neon sign is crafted with precision and care.")
                .displayOrder(0).active(true).build(),
            CompanyValue.builder().icon("🌟").title("Customer Focused")
                .description("Your satisfaction is our priority. We go above and beyond to exceed expectations.")
                .displayOrder(1).active(true).build(),
            CompanyValue.builder().icon("💡").title("Innovation")
                .description("We embrace new technologies and methods to deliver the best neon experiences.")
                .displayOrder(2).active(true).build(),
            CompanyValue.builder().icon("🤝").title("Trust & Transparency")
                .description("Honest communication and reliable service in every interaction.")
                .displayOrder(3).active(true).build()
        };

        for (CompanyValue value : values) {
            companyValueRepository.save(value);
        }
        log.info("Seeded {} company values", values.length);
    }

    private void seedStats() {
        Stat[] stats = {
            Stat.builder().number("500+").label("Happy Clients").displayOrder(0).build(),
            Stat.builder().number("1000+").label("Custom Signs Created").displayOrder(1).build(),
            Stat.builder().number("50+").label("Events Illuminated").displayOrder(2).build(),
            Stat.builder().number("5★").label("Average Rating").displayOrder(3).build()
        };

        for (Stat stat : stats) {
            statRepository.save(stat);
        }
        log.info("Seeded {} stats", stats.length);
    }

    private void seedContactInfo() {
        ContactInfo[] contacts = {
            ContactInfo.builder().icon("📧").title("Email")
                .info("hello@flexneon.com").link("mailto:hello@flexneon.com")
                .displayOrder(0).active(true).build(),
            ContactInfo.builder().icon("📱").title("Phone")
                .info("+1 (555) 123-4567").link("tel:+15551234567")
                .displayOrder(1).active(true).build(),
            ContactInfo.builder().icon("📍").title("Location")
                .info("Los Angeles, CA").link(null)
                .displayOrder(2).active(true).build()
        };

        for (ContactInfo contact : contacts) {
            contactInfoRepository.save(contact);
        }
        log.info("Seeded {} contact info items", contacts.length);
    }

    private void seedFAQs() {
        FAQ[] faqs = {
            FAQ.builder().question("How long does it take to make a custom neon sign?")
                .answer("Typically 2-3 weeks from design approval to delivery. Rush orders may be available.")
                .displayOrder(0).active(true).build(),
            FAQ.builder().question("Can I use neon signs outdoors?")
                .answer("Yes! We offer weatherproof options designed specifically for outdoor use.")
                .displayOrder(1).active(true).build(),
            FAQ.builder().question("How much does a custom neon sign cost?")
                .answer("Prices vary based on size, complexity, and colors. Most signs range from $200-$800.")
                .displayOrder(2).active(true).build(),
            FAQ.builder().question("Do you offer installation services?")
                .answer("Yes, we provide professional installation services in the Los Angeles area.")
                .displayOrder(3).active(true).build()
        };

        for (FAQ faq : faqs) {
            faqRepository.save(faq);
        }
        log.info("Seeded {} FAQs", faqs.length);
    }

    private void seedRentalPackages() {
        RentalPackage[] packages = {
            RentalPackage.builder().name("Basic").price("$150")
                .duration("1 day")
                .features("Small to medium signs||Setup assistance||24-hour rental")
                .color("blue").popular(false).displayOrder(0).active(true).build(),
            RentalPackage.builder().name("Premium").price("$250")
                .duration("2 days")
                .features("Medium to large signs||Full installation||48-hour rental||Free backup sign")
                .color("purple").popular(true).displayOrder(1).active(true).build(),
            RentalPackage.builder().name("Ultimate").price("$400")
                .duration("Weekend")
                .features("Any size signs||Professional installation||Friday-Monday rental||Multiple signs||Free delivery")
                .color("pink").popular(false).displayOrder(2).active(true).build()
        };

        for (RentalPackage pkg : packages) {
            rentalPackageRepository.save(pkg);
        }
        log.info("Seeded {} rental packages", packages.length);
    }

    private void seedOccasions() {
        Occasion[] occasions = {
            Occasion.builder().icon("💒").name("Weddings")
                .description("Make your special day unforgettable with romantic neon signs")
                .displayOrder(0).active(true).build(),
            Occasion.builder().icon("🎉").name("Parties")
                .description("Light up your celebration with vibrant, eye-catching neon")
                .displayOrder(1).active(true).build(),
            Occasion.builder().icon("🏢").name("Corporate Events")
                .description("Professional neon signage for company events and conferences")
                .displayOrder(2).active(true).build(),
            Occasion.builder().icon("🎬").name("Photo Shoots")
                .description("Perfect backdrop for photography and video production")
                .displayOrder(3).active(true).build()
        };

        for (Occasion occasion : occasions) {
            occasionRepository.save(occasion);
        }
        log.info("Seeded {} occasions", occasions.length);
    }

    private void seedSiteSettings() {
        SiteSettings[] settings = {
            SiteSettings.builder().key("site_name").value("FlexNeon")
                .type(SiteSettings.SettingType.STRING).build(),
            SiteSettings.builder().key("tagline").value("Custom Neon Signs for Every Occasion")
                .type(SiteSettings.SettingType.STRING).build(),
            SiteSettings.builder().key("footer_description")
                .value("Transform any space with stunning, handcrafted neon signs.")
                .type(SiteSettings.SettingType.STRING).build(),
            SiteSettings.builder().key("contact_email").value("hello@flexneon.com")
                .type(SiteSettings.SettingType.STRING).build(),
            SiteSettings.builder().key("contact_phone").value("+1 (555) 123-4567")
                .type(SiteSettings.SettingType.STRING).build(),
            SiteSettings.builder().key("instagram_url").value("https://instagram.com/flexneon")
                .type(SiteSettings.SettingType.STRING).build(),
            SiteSettings.builder().key("facebook_url").value("https://facebook.com/flexneon")
                .type(SiteSettings.SettingType.STRING).build()
        };

        for (SiteSettings setting : settings) {
            siteSettingsRepository.save(setting);
        }
        log.info("Seeded {} site settings", settings.length);
    }
}
