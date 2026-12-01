package com.impal3d.ecommerce.controller;

import com.impal3d.ecommerce.model.Newsletter;
import com.impal3d.ecommerce.service.NewsletterService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/newsletter")
public class NewsletterController {
    private final NewsletterService service;

    public NewsletterController(NewsletterService service) {
        this.service = service;
    }

    @GetMapping
    public List<Newsletter> findAll() {
        return service.findAll();
    }

    @PostMapping
    public Newsletter create(@RequestBody Newsletter newsletter) {
        return service.create(newsletter);
    }
}
