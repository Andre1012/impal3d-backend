package com.impal3d.ecommerce.DTO;

import com.impal3d.ecommerce.model.Category;

public class CategoryResponse {
    private Integer id;
    private String name;
    private String slug;
    private String imageUrl;

    public CategoryResponse(Category c) {
        this.id = c.getId();
        this.name = c.getName();
        this.slug = c.getSlug();
        this.imageUrl = c.getImageUrl();
    }

    public Integer getId() { return id; }
    public String getName() { return name; }
    public String getSlug() { return slug; }
    public String getImageUrl() { return imageUrl; }
}
