package com.impal3d.ecommerce.DTO;

import com.impal3d.ecommerce.model.ProductVariant;
import java.math.BigDecimal;

public record ProductVariantResponse(Integer id,
                                     Integer productId,
                                     String sku,
                                     String color,
                                     String size,
                                     BigDecimal price,
                                     Integer stock
) {
    public static ProductVariantResponse from (ProductVariant pv) {
        return new ProductVariantResponse(pv.getId(),
                pv.getProductId(),
                pv.getSku(),
                pv.getColor(),
                pv.getSize(),
                pv.getPrice(),
                pv.getStock());
    }
}
