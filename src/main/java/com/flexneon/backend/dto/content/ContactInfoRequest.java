package com.flexneon.backend.dto.content;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ContactInfoRequest {

    @NotBlank(message = "Icon is required")
    private String icon;

    @NotBlank(message = "Title is required")
    private String title;

    @NotBlank(message = "Info is required")
    private String info;

    private String link;

    private Integer displayOrder;

    private Boolean active;
}
