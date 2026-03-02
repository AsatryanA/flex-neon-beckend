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
public class ShowcaseItemRequest {

    @NotBlank(message = "Title is required")
    private String title;

    @NotBlank(message = "Color is required")
    private String color;

    private Integer displayOrder;

    private Boolean active;
}
