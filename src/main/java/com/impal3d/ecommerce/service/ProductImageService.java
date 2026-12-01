
package com.impal3d.ecommerce.service;

import com.impal3d.ecommerce.model.ProductImage;
import com.impal3d.ecommerce.repository.ProductImageRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductImageService {

    private final ProductImageRepository repository;

    public ProductImageService(ProductImageRepository repository) {
        this.repository = repository;
    }

    public List<ProductImage> findAll() {
        return repository.findAll();
    }

    public List<ProductImage> findByProductId(Integer productId) {
        return repository.findByProductId(productId);
    }

    public ProductImage save(ProductImage image) {
        return repository.save(image);
    }

    public void delete(Integer id) {
        repository.deleteById(id);
    }
}
