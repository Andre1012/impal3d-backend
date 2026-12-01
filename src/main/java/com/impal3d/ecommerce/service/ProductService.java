
package com.impal3d.ecommerce.service;

import jakarta.transaction.Transactional;

import com.impal3d.ecommerce.DTO.ProductRequest;
import com.impal3d.ecommerce.DTO.ProductResponse;
import com.impal3d.ecommerce.exception.ProductNotFoundException;
import com.impal3d.ecommerce.model.Product;
import com.impal3d.ecommerce.repository.ProductRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repository;

    // Inyección de dependencias
    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    // Consultar todos los productos
    public List<ProductResponse> findAll() {
        return repository.findAll()
                .stream()
                .map(ProductResponse::from)
                .toList();
    }

    // Consultar producto por ID
    public ProductResponse findId(Long id) {
        return ProductResponse.from(require(id));
    }

    // Validar si existe un producto por ID
    private Product require(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }

    // Registrar producto
    @Transactional
    public ProductResponse create(ProductRequest r) {

        Product p = new Product();

        apply(p, r);

        return ProductResponse.from(repository.save(p));
    }

    // Actualizar producto
    @Transactional
    public ProductResponse update(Long id, ProductRequest r) {

        Product p = require(id);

        apply(p, r);

        return ProductResponse.from(repository.save(p));
    }

    // Eliminar producto
    @Transactional
    public void delete(Long id) {
        repository.delete(require(id));
    }

    // Asignar los valores del Request a Product
    private void apply(Product p, ProductRequest r) {

        p.setCategoryId(r.categoryId());
        p.setSku(r.sku());
        p.setName(r.name());
        p.setSlug(r.slug());
        p.setDescription(r.description());
        p.setPrice(r.price());
        p.setOldPrice(r.oldPrice());
        p.setMaterialCost(r.materialCost());
        p.setStock(r.stock());
        p.setLowStockAlert(r.lowStockAlert());
        p.setAllowBackorder(r.allowBackorder());
        p.setStatus(r.status());
        p.setNew(r.isNew());
        p.setFeatured(r.isFeatured());
        p.setCustomizable(r.isCustomizable());
        p.setMaterial(r.material());
        p.setPrintHours(r.printHours());
        p.setProductionDays(r.productionDays());
        p.setWeightG(r.weightG());
        p.setShippingWeightG(r.shippingWeightG());
        p.setDimensions(r.dimensions());
    }
}

