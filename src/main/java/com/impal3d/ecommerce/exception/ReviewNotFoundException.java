package com.impal3d.ecommerce.exception;

public class ReviewNotFoundException extends RuntimeException{
    public ReviewNotFoundException(Integer id) {
        super("Resena no encontrada" + id);
    }
}
