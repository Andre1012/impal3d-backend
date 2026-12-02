package com.impal3d.ecommerce.service;

import com.impal3d.ecommerce.DTO.CategoryRequest;
import com.impal3d.ecommerce.exception.CategoryNotFoundException;
import com.impal3d.ecommerce.model.Category;
import com.impal3d.ecommerce.repository.CategoryRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class CategoryService {

    private final CategoryRepository repository;

    public CategoryService(CategoryRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<Category> findAll() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public Category findById(Integer id) {
        return repository.findById(id).orElseThrow(() -> new CategoryNotFoundException(id));
    }

    @Transactional
    public Category create(CategoryRequest req) {
        if (repository.existsBySlug(req.getSlug())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "El slug ya existe");
        }
        Category c = new Category();
        c.setName(req.getName());
        c.setSlug(req.getSlug());
        c.setImageUrl(req.getImageUrl());
        return repository.save(c);
    }

    @Transactional
    public Category update(Integer id, CategoryRequest req) {
        Category c = findById(id);
        if (!c.getSlug().equals(req.getSlug()) && repository.existsBySlug(req.getSlug())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "El slug ya existe");
        }
        c.setName(req.getName());
        c.setSlug(req.getSlug());
        c.setImageUrl(req.getImageUrl());
        return repository.save(c);
    }

    @Transactional
    public void delete(Integer id) {
        repository.delete(findById(id));
    }
}
