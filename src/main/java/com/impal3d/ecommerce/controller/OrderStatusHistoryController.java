package com.impal3d.ecommerce.controller;

import com.impal3d.ecommerce.DTO.OrderStatusHistoryRequest;
import com.impal3d.ecommerce.DTO.OrderStatusHistoryResponse;
import com.impal3d.ecommerce.service.OrderStatusHistoryService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController

@RequestMapping("/api/order-status-history")
public class OrderStatusHistoryController {

    private final OrderStatusHistoryService service;

    // Inyección de dependencias
    public OrderStatusHistoryController(OrderStatusHistoryService service) {
        this.service = service;
    }


    // Consultar todos los registros
    @GetMapping
    public List<OrderStatusHistoryResponse> findAll() {
        return service.findAll();
    }


    // Consultar un registro por su ID
    @GetMapping("/{id}")
    public OrderStatusHistoryResponse findId(@PathVariable("id") Integer id) {
        return service.findId(id);
    }


    // Consultar el historial completo de un pedido
    @GetMapping("/order/{orderId}")
    public List<OrderStatusHistoryResponse> findByOrderId(@PathVariable("orderId") Integer orderId) {
        return service.findByOrderId(orderId);
    }


    // Registrar nuevo cambio de estado
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public OrderStatusHistoryResponse create(@Valid @RequestBody OrderStatusHistoryRequest request) {
        return service.create(request);
    }

}