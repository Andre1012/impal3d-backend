package com.impal3d.ecommerce.service;

import com.impal3d.ecommerce.model.Newsletter;
import com.impal3d.ecommerce.repository.NewsletterRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NewsletterService {
    private final NewsletterRepository repository;

    public NewsletterService(NewsletterRepository repository) {
        this.repository = repository;
    }

    public List<Newsletter> findAll() {
        return repository.findAll();
    }

    public Newsletter create(Newsletter subscriber) {
        return repository.save(subscriber);
    }
}
