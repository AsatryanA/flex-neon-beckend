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
public class StatRequest {

    @NotBlank(message = "Number is required")
    private String number;

    @NotBlank(message = "Label is required")
    private String label;

    private Integer displayOrder;

    private Boolean active;
}
