package com.flexneon.backend.dto.content;

import com.flexneon.backend.entity.SiteSettings.SettingType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SiteSettingsResponse {
    private Long id;
    private String key;
    private String value;
    private SettingType type;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
