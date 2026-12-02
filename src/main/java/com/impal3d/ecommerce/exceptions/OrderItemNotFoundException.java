package com.impal3d.ecommerce.exception;

public class OrderItemNotFoundException extends RuntimeException {

    public OrderItemNotFoundException(Long id) {
        super("Artículo de pedido no encontrado con ID: " + id);
    }

}
