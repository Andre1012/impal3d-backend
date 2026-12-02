package com.impal3d.ecommerce.service;

import com.impal3d.ecommerce.DTO.ThemeRequest;
import com.impal3d.ecommerce.exception.ThemeNotFoundException;
import com.impal3d.ecommerce.model.Theme;
import com.impal3d.ecommerce.repository.ThemeRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ThemeService {

    private final ThemeRepository repository;

    public ThemeService(ThemeRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<Theme> findAll() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public Theme findById(Integer id) {
        return repository.findById(id).orElseThrow(() -> new ThemeNotFoundException(id));
    }

    @Transactional
    public Theme create(ThemeRequest req) {
        if (repository.existsBySlug(req.getSlug())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "El slug ya existe");
        }
        Theme t = new Theme();
        t.setName(req.getName());
        t.setSlug(req.getSlug());
        return repository.save(t);
    }

    @Transactional
    public Theme update(Integer id, ThemeRequest req) {
        Theme t = findById(id);
        if (!t.getSlug().equals(req.getSlug()) && repository.existsBySlug(req.getSlug())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "El slug ya existe");
        }
        t.setName(req.getName());
        t.setSlug(req.getSlug());
        return repository.save(t);
    }

    public void delete(Integer id) {
        Theme t = findById(id);
        try {
            repository.delete(t);
            repository.flush();
        } catch (DataIntegrityViolationException e) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "No se puede eliminar: la temática está en uso");
        }
    }
}
