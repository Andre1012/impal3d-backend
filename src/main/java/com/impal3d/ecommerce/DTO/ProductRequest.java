
package com.impal3d.ecommerce.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Pattern;

import java.math.BigDecimal;

public record ProductRequest(

        @NotNull
        @Min(1)
        Integer categoryId,

        @NotBlank
        @Size(max = 30)
        String sku,

        @NotBlank
        @Size(max = 100)
        String name,

        @NotBlank
        @Size(max = 120)
        String slug,

        @Size(max = 5000)
        String description,

        @NotNull
        @DecimalMin("0.01")

        @Digits(integer = 8, fraction = 2)
        BigDecimal price,

        @DecimalMin("0.00")
        @Digits(integer = 8, fraction = 2)
        BigDecimal oldPrice,

        @DecimalMin("0.00")
        @Digits(integer = 8, fraction = 2)
        BigDecimal materialCost,

        @NotNull
        @Min(0)
        Integer stock,

        @Min(0)
        Integer lowStockAlert,

        Boolean allowBackorder,

        @Pattern(regexp = "activo|borrador|pausado")
        String status,

        Boolean isNew,

        Boolean isFeatured,

        Boolean isCustomizable,

        @Pattern(regexp = "PLA|PLA\\+|PETG|TPU")
        String material,

        @DecimalMin("0.0")
        @Digits(integer = 4, fraction = 1)
        BigDecimal printHours,

        @Min(0)
        Integer productionDays,

        @Min(0)
        Integer weightG,

        @Min(0)
        Integer shippingWeightG,

        @Size(max = 30)
        String dimensions

) {}


