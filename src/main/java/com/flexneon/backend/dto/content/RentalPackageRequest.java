package com.flexneon.backend.dto.content;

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
public class RentalPackageRequest {

    @NotBlank(message = "Name is required")
    private String name;

    @NotBlank(message = "Price is required")
    private String price;

    @NotBlank(message = "Duration is required")
    private String duration;

    @NotNull(message = "Features are required")
    private Object features;

    private String color;

    private Boolean popular;

    private Integer displayOrder;

    private Boolean active;
}
