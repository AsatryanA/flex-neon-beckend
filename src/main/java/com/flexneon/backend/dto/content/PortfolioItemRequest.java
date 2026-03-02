package com.flexneon.backend.dto.content;

import com.flexneon.backend.entity.Category;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PortfolioItemRequest {

    @NotBlank(message = "Title is required")
    private String title;

    @NotNull(message = "Category is required")
    private Category category;

    private String color;

    @NotBlank(message = "Image URL is required")
    private String imageUrl;

    private Integer displayOrder;

    private Boolean active;
}
