
package com.impal3d.ecommerce.controller;

// Imports de validación
import jakarta.validation.Valid;

// Imports de DTO
import com.impal3d.ecommerce.DTO.ProductRequest;
import com.impal3d.ecommerce.DTO.ProductResponse;

// Import del servicio
import com.impal3d.ecommerce.service.ProductService;

// Imports de Spring
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

// Imports de Java
import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/product")
public class ProductController {

    private final ProductService service;

    // Inyección de dependencias
    @Autowired
    public ProductController(ProductService service) {
        this.service = service;
    }

    // GET: Obtener todos los productos
    @GetMapping
    public List<ProductResponse> findAll() {
        return service.findAll();
    }

    // GET: Buscar producto por ID
    @GetMapping("/{id}")
    public ProductResponse findId(@PathVariable("id") Long id) {
        return service.findId(id);
    }

    // POST: Crear producto
    @PostMapping
    public ResponseEntity<ProductResponse> create(
            @Valid @RequestBody ProductRequest request) {

        ProductResponse result = service.create(request);

        return ResponseEntity
                .created(URI.create("/api/products/" + result.id()))
                .body(result);
    }

    // PUT: Actualizar producto
    @PutMapping("/{id}")
    public ProductResponse update(
            @PathVariable("id") Long id,
            @Valid @RequestBody ProductRequest request) {

        return service.update(id, request);
    }

    // DELETE: Eliminar producto
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable("id") Long id) {

        service.delete(id);

        return ResponseEntity.noContent().build();
    }

}
