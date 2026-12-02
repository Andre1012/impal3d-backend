package com.impal3d.ecommerce.controller;

import com.impal3d.ecommerce.DTO.ThemeRequest;
import com.impal3d.ecommerce.DTO.ThemeResponse;
import com.impal3d.ecommerce.service.ThemeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/themes")
public class ThemeController {

    private final ThemeService service;

    public ThemeController(ThemeService service) {
        this.service = service;
    }

    @GetMapping
    public List<ThemeResponse> getAll() {
        return service.findAll().stream().map(ThemeResponse::new).toList();
    }

    @GetMapping("/{id}")
    public ThemeResponse getById(@PathVariable Integer id) {
        return new ThemeResponse(service.findById(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ThemeResponse create(@Valid @RequestBody ThemeRequest req) {
        return new ThemeResponse(service.create(req));
    }

    @PutMapping("/{id}")
    public ThemeResponse update(@PathVariable Integer id, @Valid @RequestBody ThemeRequest req) {
        return new ThemeResponse(service.update(id, req));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id) {
        service.delete(id);
    }
}
