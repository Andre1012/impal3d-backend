package com.impal3d.ecommerce.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Min;

import java.math.BigDecimal;

// Datos que llegan en POST / PUT para un artículo del pedido
public record OrderItemRequest(

        @NotNull
        @Min(1)
        Long orderId,

        @NotNull
        @Min(1)
        Long productId,

        // Opcional: solo si el producto tiene variante
        @Min(1)
        Long variantId,

        @NotBlank
        @Size(max = 100)
        String productName,

        @Size(max = 80)
        String variantName,

        @NotNull
        @DecimalMin("0.01")
        @Digits(integer = 8, fraction = 2)
        BigDecimal price,

        @NotNull
        @Min(1)
        Integer quantity

) {}
