package com.impal3d.ecommerce.controller;

import com.impal3d.ecommerce.DTO.ContactMessageRequest;
import com.impal3d.ecommerce.DTO.ContactMessageResponse;
import com.impal3d.ecommerce.service.ContactMessageService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/contact-messages")
public class ContactMessageController {

    private final ContactMessageService service;

    // Inyección de dependencias mediante el constructor
    public ContactMessageController(ContactMessageService service) {
        this.service = service;
    }


    // Consultar todos los mensajes
    @GetMapping
    public List<ContactMessageResponse> findAll() {

        return service.findAll();
    }


    // Consultar un mensaje por su ID
    @GetMapping("/{id}")
    public ContactMessageResponse findId(
            @PathVariable("id") Integer id) {

        return service.findId(id);
    }


    // Registrar un mensaje nuevo
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ContactMessageResponse create(
            @Valid @RequestBody ContactMessageRequest request) {

        return service.create(request);
    }


    // Marcar un mensaje como respondido
    @PatchMapping("/{id}/answered")
    public ContactMessageResponse markAsAnswered(
            @PathVariable("id") Integer id) {

        return service.markAsAnswered(id);
    }


    // Eliminar un mensaje por su ID
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable("id") Integer id) {

        service.delete(id);
    }

}
