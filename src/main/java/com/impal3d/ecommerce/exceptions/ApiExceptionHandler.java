
package com.impal3d.ecommerce.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice
public class ApiExceptionHandler {

    // Manejo de error 404: producto no encontrado
    @ExceptionHandler(ProductNotFoundException.class)
    public ResponseEntity<Map<String, String>> notFound(
            ProductNotFoundException e) {

        return ResponseEntity
                .status(404)
                .body(Map.of("error", e.getMessage()));
    }

    // Manejo de error 404: artículo de pedido no encontrado
    @ExceptionHandler(OrderItemNotFoundException.class)
    public ResponseEntity<Map<String, String>> orderItemNotFound(
            OrderItemNotFoundException e) {

        return ResponseEntity
                .status(404)
                .body(Map.of("error", e.getMessage()));
    }

    // Manejo de error 400: datos inválidos
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> invalid(
            MethodArgumentNotValidException e) {

        Map<String, String> errors = new LinkedHashMap<>();

        e.getBindingResult()
                .getFieldErrors()
                .forEach(f -> errors.put(
                        f.getField(),
                        f.getDefaultMessage()
                ));

        return ResponseEntity
                .badRequest()
                .body(errors);
    }
}
