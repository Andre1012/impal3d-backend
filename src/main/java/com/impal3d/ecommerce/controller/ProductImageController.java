package com.impal3d.ecommerce.controller;

import com.impal3d.ecommerce.model.ProductImage;
import com.impal3d.ecommerce.service.ProductImageService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/product-images")
public class ProductImageController {

    private final ProductImageService service;

    public ProductImageController(ProductImageService service) {
        this.service = service;
    }

    @GetMapping
    public List<ProductImage> findAll() {
        return service.findAll();
    }

    @GetMapping("/product/{productId}")
    public List<ProductImage> findByProductId(
            @PathVariable Integer productId) {
        return service.findByProductId(productId);
    }

    @PostMapping
    public ProductImage save(@RequestBody ProductImage image) {
        return service.save(image);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        service.delete(id);
    }
}
