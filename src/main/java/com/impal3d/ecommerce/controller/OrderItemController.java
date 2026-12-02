package com.impal3d.ecommerce.controller;

// Imports de validación
import jakarta.validation.Valid;

// Imports de DTO
import com.impal3d.ecommerce.DTO.OrderItemRequest;
import com.impal3d.ecommerce.DTO.OrderItemResponse;

// Import del servicio
import com.impal3d.ecommerce.service.OrderItemService;

// Imports de Spring
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

// Imports de Java
import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/order-items")
public class OrderItemController {

    private final OrderItemService service;

    // Inyección de dependencias
    public OrderItemController(OrderItemService service) {
        this.service = service;
    }

    // GET: Obtener todos los artículos
    @GetMapping
    public List<OrderItemResponse> findAll() {
        return service.findAll();
    }

    // GET: Buscar artículo por ID
    @GetMapping("/{id}")
    public OrderItemResponse findId(@PathVariable("id") Long id) {
        return service.findId(id);
    }

    // GET: Artículos de un pedido
    @GetMapping("/order/{orderId}")
    public List<OrderItemResponse> findByOrder(@PathVariable("orderId") Long orderId) {
        return service.findByOrder(orderId);
    }

    // POST: Crear artículo
    @PostMapping
    public ResponseEntity<OrderItemResponse> create(
            @Valid @RequestBody OrderItemRequest request) {

        OrderItemResponse result = service.create(request);

        return ResponseEntity
                .created(URI.create("/api/order-items/" + result.id()))
                .body(result);
    }

    // PUT: Actualizar artículo
    @PutMapping("/{id}")
    public OrderItemResponse update(
            @PathVariable("id") Long id,
            @Valid @RequestBody OrderItemRequest request) {

        return service.update(id, request);
    }

    // DELETE: Eliminar artículo
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable("id") Long id) {

        service.delete(id);

        return ResponseEntity.noContent().build();
    }

}
