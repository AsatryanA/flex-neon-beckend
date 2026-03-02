package com.flexneon.backend.dto.content;

import jakarta.validation.constraints.NotBlank;
import com.fasterxml.jackson.annotation.JsonAlias;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StorySectionRequest {

    @NotBlank(message = "Content is required")
    private String content;

    @JsonAlias("sectionOrder")
    private Integer displayOrder;

    private Boolean active;
}
