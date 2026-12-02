package com.impal3d.ecommerce.DTO;

import com.impal3d.ecommerce.model.ContactMessage;
import java.time.LocalDateTime;

// DTO encargado de devolver la información del mensaje
public record ContactMessageResponse(

        Integer id,
        String fullName,
        String email,
        String phone,
        String subject,
        String message,
        Boolean answered,
        LocalDateTime createdAt

) {

    // Convierte una entidad ContactMessage en un DTO Response
    public static ContactMessageResponse from(ContactMessage c) {

        return new ContactMessageResponse(
                c.getId(),
                c.getFullName(),
                c.getEmail(),
                c.getPhone(),
                c.getSubject(),
                c.getMessage(),
                c.getAnswered(),
                c.getCreatedAt()
        );
    }

}

