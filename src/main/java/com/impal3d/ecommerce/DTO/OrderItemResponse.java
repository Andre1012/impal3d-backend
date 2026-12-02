package com.impal3d.ecommerce.DTO;

import com.impal3d.ecommerce.model.OrderItem;

import java.math.BigDecimal;

public record OrderItemResponse(
        Long id,
        Long orderId,
        Long productId,
        Long variantId,
        String productName,
        String variantName,
        BigDecimal price,
        Integer quantity,
        BigDecimal lineTotal
) {

    // Método para convertir OrderItem en OrderItemResponse
    public static OrderItemResponse from(OrderItem i) {
        // total de la línea = precio * cantidad
        BigDecimal lineTotal = (i.getPrice() != null && i.getQuantity() != null)
                ? i.getPrice().multiply(BigDecimal.valueOf(i.getQuantity()))
                : null;

        return new OrderItemResponse(
                i.getId(),
                i.getOrderId(),
                i.getProductId(),
                i.getVariantId(),
                i.getProductName(),
                i.getVariantName(),
                i.getPrice(),
                i.getQuantity(),
                lineTotal
        );
    }
}
