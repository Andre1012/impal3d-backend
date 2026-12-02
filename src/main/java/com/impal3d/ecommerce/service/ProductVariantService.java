package com.impal3d.ecommerce.service;

import com.impal3d.ecommerce.DTO.ProductVariantRequest;
import com.impal3d.ecommerce.DTO.ProductVariantResponse;
import com.impal3d.ecommerce.exception.ProductVariantNotFoundException;
import com.impal3d.ecommerce.model.ProductVariant;
import com.impal3d.ecommerce.repository.ProductVariantRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductVariantService {
    private final ProductVariantRepository repository;

    public ProductVariantService(ProductVariantRepository repository){
        this.repository = repository;
    }

    public List<ProductVariantResponse> findAll(){
        return repository.findAll().stream().map(ProductVariantResponse::from).toList();
    }

    // Metodo que muestra variantes por id
    public ProductVariantResponse findId(Integer id){
        return ProductVariantResponse.from(require(id));
    }

    // Metodo que valida la existencia de una variante por id
    private ProductVariant require(Integer id){
        return repository.findById(id).orElseThrow(() -> new ProductVariantNotFoundException(id));
    }

    // Registrar variante -> Metodo create
    @Transactional
    public ProductVariantResponse create(ProductVariantRequest r){
        ProductVariant pv = new ProductVariant();
        apply(pv, r);
        return ProductVariantResponse.from(repository.save(pv));
    }

    // Actualizar una variante -> Metodo update
    @Transactional
    public ProductVariantResponse update(Integer id, ProductVariantRequest r){
        ProductVariant pv = require(id);
        apply(pv, r);
        return ProductVariantResponse.from(repository.save(pv));
    }

    // Eliminar
    @Transactional
    public void delete(Integer id){
        repository.delete(require(id));
    }


    private void apply(ProductVariant pv, ProductVariantRequest r){
        pv.setProductId(r.productId());
        pv.setSku(r.sku());
        pv.setColor(r.color());
        pv.setSize(r.size());
        pv.setPrice(r.price());
        pv.setStock(r.stock());
    }
}
