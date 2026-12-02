package com.impal3d.ecommerce.exception;

public class ProductVariantNotFoundException extends RuntimeException{
    public ProductVariantNotFoundException(Integer id) {
        super("Variante de producto no encontrada" + id);
    }
}
