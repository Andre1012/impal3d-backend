package com.impal3d.ecommerce.controller;

import com.impal3d.ecommerce.DTO.ReviewRequest;
import com.impal3d.ecommerce.DTO.ReviewResponse;
import com.impal3d.ecommerce.service.ReviewService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController // Indica a Springboot que la clase funcionara como un controlador REST, recibe y entiende peticiones
@RequestMapping("/api/reviews") // Asocia peticiones de HTTP, permite establecer rutas básicas (endpoints)
public class ReviewController {
    private final ReviewService service;

    // Inyección de dependencias automática
    @Autowired
    public ReviewController(ReviewService service){
        this.service = service;
    }

    // ********************** CRUD *********************************
    @GetMapping // Permite asociar un método de tipo Get
    public List<ReviewResponse> findAll(){
        return service.findAll();
    }

    // Select por id
    @GetMapping("/{id}")
    public ReviewResponse findId(@PathVariable("id") Integer id){ // el metodo findId existe en la capa de service
        return service.findId(id);
    }

    // Insert
    @PostMapping
    public ResponseEntity<ReviewResponse> create(@Valid @RequestBody ReviewRequest request){
        ReviewResponse result = service.create(request);
        return ResponseEntity.created(URI.create("/api/reviews" + result.id())).body(result);
    }

    // Update
    @PutMapping("/{id}")
    public ReviewResponse update(@PathVariable("id") Integer id, @Valid @RequestBody ReviewRequest request){
        return service.update(id, request);
    }

    // Delete
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Integer id){
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
