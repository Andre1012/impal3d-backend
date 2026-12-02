package com.impal3d.ecommerce.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;

// Data Transfer Object encargado de recibir y validar los datos del cliente
public record ContactMessageRequest(
        @NotBlank
        @Size(max = 100) String fullName,

        @NotBlank
        @Email
        @Size(max = 100) String email,

        @Pattern(regexp = "[0-9]{10}|^$") String phone,

        @NotBlank
        @Size(max = 80) String subject,

        @NotBlank String message
){}
