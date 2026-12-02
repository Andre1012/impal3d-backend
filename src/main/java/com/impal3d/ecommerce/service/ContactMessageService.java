package com.impal3d.ecommerce.service;

import jakarta.transaction.Transactional;
import com.impal3d.ecommerce.DTO.ContactMessageRequest;
import com.impal3d.ecommerce.DTO.ContactMessageResponse;
import com.impal3d.ecommerce.model.ContactMessage;
import com.impal3d.ecommerce.repository.ContactMessageRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.List;

// Lógica del e-commerce
@Service
public class ContactMessageService {

    private final ContactMessageRepository repository;

    // Inyección de dependencias mediante el constructor
    public ContactMessageService(ContactMessageRepository repository) {
        this.repository = repository;
    }


    // Consultar todos los mensajes
    public List<ContactMessageResponse> findAll() {

        return repository.findAll()
                .stream()
                .map(ContactMessageResponse::from)
                .toList();
    }


    // Consultar un mensaje por su ID
    public ContactMessageResponse findId(Integer id) {

        return ContactMessageResponse.from(require(id));
    }


    // Comprueba que el mensaje exista
    private ContactMessage require(Integer id) {

        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Mensaje de contacto no encontrado: " + id
                ));
    }


    // Registrar un mensaje nuevo
    @Transactional
    public ContactMessageResponse create(ContactMessageRequest r) {

        ContactMessage c = new ContactMessage();

        apply(c, r);

        return ContactMessageResponse.from(repository.save(c));
    }


    // Marcar un mensaje como respondido
    @Transactional
    public ContactMessageResponse markAsAnswered(Integer id) {

        ContactMessage c = require(id);

        c.setAnswered(true);

        return ContactMessageResponse.from(repository.save(c));
    }


    // Eliminar un mensaje
    @Transactional
    public void delete(Integer id) {

        repository.delete(require(id));
    }


    // Transferir los datos del DTO a la entidad
    private void apply(ContactMessage c, ContactMessageRequest r) {

        c.setFullName(r.fullName());
        c.setEmail(r.email());
        c.setPhone(r.phone());
        c.setSubject(r.subject());
        c.setMessage(r.message());
    }

}