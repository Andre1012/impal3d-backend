package com.impal3d.ecommerce.service;

import jakarta.transaction.Transactional;

import com.impal3d.ecommerce.DTO.OrderItemRequest;
import com.impal3d.ecommerce.DTO.OrderItemResponse;
import com.impal3d.ecommerce.exception.OrderItemNotFoundException;
import com.impal3d.ecommerce.model.OrderItem;
import com.impal3d.ecommerce.repository.OrderItemRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderItemService {

    private final OrderItemRepository repository;

    // Inyección de dependencias
    public OrderItemService(OrderItemRepository repository) {
        this.repository = repository;
    }

    // Consultar todos los artículos
    public List<OrderItemResponse> findAll() {
        return repository.findAll()
                .stream()
                .map(OrderItemResponse::from)
                .toList();
    }

    // Consultar artículo por ID
    public OrderItemResponse findId(Long id) {
        return OrderItemResponse.from(require(id));
    }

    // Consultar los artículos de un pedido
    public List<OrderItemResponse> findByOrder(Long orderId) {
        return repository.findByOrderId(orderId)
                .stream()
                .map(OrderItemResponse::from)
                .toList();
    }

    // Validar si existe un artículo por ID
    private OrderItem require(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new OrderItemNotFoundException(id));
    }

    // Registrar artículo
    @Transactional
    public OrderItemResponse create(OrderItemRequest r) {

        OrderItem i = new OrderItem();

        apply(i, r);

        return OrderItemResponse.from(repository.save(i));
    }

    // Actualizar artículo
    @Transactional
    public OrderItemResponse update(Long id, OrderItemRequest r) {

        OrderItem i = require(id);

        apply(i, r);

        return OrderItemResponse.from(repository.save(i));
    }

    // Eliminar artículo
    @Transactional
    public void delete(Long id) {
        repository.delete(require(id));
    }

    // Asignar los valores del Request a OrderItem
    private void apply(OrderItem i, OrderItemRequest r) {

        i.setOrderId(r.orderId());
        i.setProductId(r.productId());
        i.setVariantId(r.variantId());
        i.setProductName(r.productName());
        i.setVariantName(r.variantName());
        i.setPrice(r.price());
        i.setQuantity(r.quantity());
    }
}
