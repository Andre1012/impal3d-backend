package com.impal3d.ecommerce.repository;
import com.impal3d.ecommerce.model.ContactMessage;
import org.springframework.data.jpa.repository.JpaRepository;

//Interfaz que accede a la tabla contact_message
public interface ContactMessageRepository
        extends JpaRepository<ContactMessage, Integer>{

}
