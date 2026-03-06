package com.flexneon.backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class UpdateLanguageRequest {

    @NotBlank(message = "Language is required")
    @Pattern(regexp = "^(en|ru|hy)$", message = "Language must be one of: en, ru, hy")
    private String language;
}
