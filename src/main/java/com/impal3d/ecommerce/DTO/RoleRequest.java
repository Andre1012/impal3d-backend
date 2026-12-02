package com.impal3d.ecommerce.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class RoleRequest {
    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 30, message = "El nombre admite máximo 30 caracteres")
    private String name;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}
