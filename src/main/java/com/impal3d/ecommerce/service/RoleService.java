package com.impal3d.ecommerce.service;

import com.impal3d.ecommerce.DTO.RoleRequest;
import com.impal3d.ecommerce.exception.RoleNotFoundException;
import com.impal3d.ecommerce.model.Role;
import com.impal3d.ecommerce.repository.RoleRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class RoleService {

    private final RoleRepository repository;

    public RoleService(RoleRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<Role> findAll() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public Role findById(Integer id) {
        return repository.findById(id).orElseThrow(() -> new RoleNotFoundException(id));
    }

    @Transactional
    public Role create(RoleRequest req) {
        if (repository.existsByName(req.getName())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "El rol ya existe");
        }
        Role r = new Role();
        r.setName(req.getName());
        return repository.save(r);
    }

    @Transactional
    public Role update(Integer id, RoleRequest req) {
        Role r = findById(id);
        if (!r.getName().equals(req.getName()) && repository.existsByName(req.getName())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "El rol ya existe");
        }
        r.setName(req.getName());
        return repository.save(r);
    }

    public void delete(Integer id) {
        Role r = findById(id);
        try {
            repository.delete(r);
            repository.flush();
        } catch (DataIntegrityViolationException e) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "No se puede eliminar: hay usuarios con este rol");
        }
    }
}
