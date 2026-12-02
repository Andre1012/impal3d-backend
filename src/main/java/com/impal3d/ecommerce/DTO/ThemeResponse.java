package com.impal3d.ecommerce.DTO;

import com.impal3d.ecommerce.model.Theme;

public class ThemeResponse {
    private Integer id;
    private String name;
    private String slug;

    public ThemeResponse(Theme t) {
        this.id = t.getId();
        this.name = t.getName();
        this.slug = t.getSlug();
    }

    public Integer getId() { return id; }
    public String getName() { return name; }
    public String getSlug() { return slug; }
}
