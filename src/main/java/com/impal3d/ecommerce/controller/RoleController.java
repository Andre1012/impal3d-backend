package com.impal3d.ecommerce.controller;

import com.impal3d.ecommerce.DTO.RoleRequest;
import com.impal3d.ecommerce.DTO.RoleResponse;
import com.impal3d.ecommerce.service.RoleService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/roles")
public class RoleController {

    private final RoleService service;

    public RoleController(RoleService service) {
        this.service = service;
    }

    @GetMapping
    public List<RoleResponse> getAll() {
        return service.findAll().stream().map(RoleResponse::new).toList();
    }

    @GetMapping("/{id}")
    public RoleResponse getById(@PathVariable Integer id) {
        return new RoleResponse(service.findById(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public RoleResponse create(@Valid @RequestBody RoleRequest req) {
        return new RoleResponse(service.create(req));
    }

    @PutMapping("/{id}")
    public RoleResponse update(@PathVariable Integer id, @Valid @RequestBody RoleRequest req) {
        return new RoleResponse(service.update(id, req));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id) {
        service.delete(id);
    }
}
