
package com.impal3d.ecommerce.DTO;

import com.impal3d.ecommerce.model.Product;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ProductResponse(
        Long id,
        Integer categoryId,
        String sku,
        String name,
        String slug,
        String description,
        BigDecimal price,
        BigDecimal oldPrice,
        BigDecimal materialCost,
        Integer stock,
        Integer lowStockAlert,
        Boolean allowBackorder,
        String status,
        Boolean isNew,
        Boolean isFeatured,
        Boolean isCustomizable,
        String material,
        BigDecimal printHours,
        Integer productionDays,
        Integer weightG,
        Integer shippingWeightG,
        String dimensions,
        LocalDateTime createdAt
) {

    // Método para convertir Product en ProductResponse
    public static ProductResponse from(Product p) {
        return new ProductResponse(
                p.getId(),
                p.getCategoryId(),
                p.getSku(),
                p.getName(),
                p.getSlug(),
                p.getDescription(),
                p.getPrice(),
                p.getOldPrice(),
                p.getMaterialCost(),
                p.getStock(),
                p.getLowStockAlert(),
                p.getAllowBackorder(),
                p.getStatus(),
                p.getNew(),
                p.getFeatured(),
                p.getCustomizable(),
                p.getMaterial(),
                p.getPrintHours(),
                p.getProductionDays(),
                p.getWeightG(),
                p.getShippingWeightG(),
                p.getDimensions(),
                p.getCreatedAt()
        );
    }
}
