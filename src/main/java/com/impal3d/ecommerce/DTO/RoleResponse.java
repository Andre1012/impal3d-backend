package com.impal3d.ecommerce.DTO;

import com.impal3d.ecommerce.model.Role;

public class RoleResponse {
    private Integer id;
    private String name;

    public RoleResponse(Role r) {
        this.id = r.getId();
        this.name = r.getName();
    }

    public Integer getId() { return id; }
    public String getName() { return name; }
}
