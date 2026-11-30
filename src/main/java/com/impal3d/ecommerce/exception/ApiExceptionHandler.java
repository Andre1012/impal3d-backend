package com.impal3d.ecommerce.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice // Centraliza eventos de tipo HTTP en los controladores
public class ApiExceptionHandler {
    // Sring MVC: Asocia un tipo de excepcion con respuestas HTTP
    @ExceptionHandler(ReviewNotFoundException.class)

    // Metodo para controlar la excepcion 404
    public ResponseEntity<Map<String, String>> notFound(ReviewNotFoundException e){
        return ResponseEntity.status(404).body(Map.of("error", e.getMessage()));
    }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> invalid(MethodArgumentNotValidException e){
        Map<String, String> errors = new LinkedHashMap<>();
        e.getBindingResult().getFieldErrors().forEach(f -> errors.put(f.getField(), f.getDefaultMessage()));
        return ResponseEntity.badRequest().body(errors);
    }
}