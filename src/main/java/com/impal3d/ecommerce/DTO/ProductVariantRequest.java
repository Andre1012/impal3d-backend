package com.impal3d.ecommerce.DTO;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record ProductVariantRequest(
        @NotNull
        Integer productId,

        @NotBlank
        @Size(max = 30)
        String sku,

        @Size(max = 40)
        String color,

        @Size(max = 20)
        String size,

        @NotNull
        @DecimalMin("0.01")
        @Digits(integer = 8, fraction = 2)
        BigDecimal price,

        @NotNull
        @Min(0)
        Integer stock
) {}
