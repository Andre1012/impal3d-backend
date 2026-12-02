package com.impal3d.ecommerce.controller;

import com.impal3d.ecommerce.DTO.ProductVariantRequest;
import com.impal3d.ecommerce.DTO.ProductVariantResponse;
import com.impal3d.ecommerce.service.ProductVariantService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController // Indica a Springboot que la clase funcionara como un controlador REST, recibe y entiende peticiones
@RequestMapping("/api/products_variant") // Asocia peticiones de HTTP, permite establecer rutas básicas (endpoints)
public class ProductVariantController {
    private final ProductVariantService service;

    // Inyección de dependencias automática
    @Autowired
    public ProductVariantController(ProductVariantService service){
        this.service = service;
    }

    // ********************** CRUD *********************************
    @GetMapping // Permite asociar un método de tipo Get
    public List<ProductVariantResponse> findAll(){
        return service.findAll();
    }

    // Select por id
    @GetMapping("/{id}")
    public ProductVariantResponse findId(@PathVariable("id") Integer id){ // el metodo findId existe en la capa de service
        return service.findId(id);
    }

    // Insert
    @PostMapping
    public ResponseEntity<ProductVariantResponse> create(@Valid @RequestBody ProductVariantRequest request){
        ProductVariantResponse result = service.create(request);
        return ResponseEntity.created(URI.create("/api/products_variant" + result.id())).body(result);
    }

    // Update
    @PutMapping("/{id}")
    public ProductVariantResponse update(@PathVariable("id") Integer id, @Valid @RequestBody ProductVariantRequest request){
        return service.update(id, request);
    }

    // Delete
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Integer id){
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
