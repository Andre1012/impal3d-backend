package com.impal3d.ecommerce.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.*;

@Entity
@Table(name = "product")

public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        private Integer categoryId;
        private String sku;
        private String name;
        private String slug;
        private String description;

        @Column(precision = 10, scale = 2)
        private BigDecimal price;

        private BigDecimal oldPrice;
        private BigDecimal materialCost;

        private Integer stock;
        private Integer lowStockAlert;

        private Boolean allowBackorder;
        private String status;

        private Boolean isNew;
        private Boolean isFeatured;
        private Boolean isCustomizable;

        private String material;
        private BigDecimal printHours;
        private Integer productionDays;
        private Integer weightG;
        private Integer shippingWeightG;
        private String dimensions;
        private LocalDateTime createdAt;
    public Product() {

    }

    public Product(
            Integer categoryId,
            String sku,
            String name,
            String slug,
            String description,
            BigDecimal price,
            BigDecimal oldPrice,
            BigDecimal materialCost,
            Integer stock,
            Integer lowStockAlert,
            Boolean allowBackorder,
            String status,
            Boolean isNew,
            Boolean isFeatured,
            Boolean isCustomizable,
            String material,
            BigDecimal printHours,
            Integer productionDays,
            Integer weightG,
            Integer shippingWeightG,
            String dimensions
    ) {
        this.categoryId = categoryId;
        this.sku = sku;
        this.name = name;
        this.slug = slug;
        this.description = description;
        this.price = price;
        this.oldPrice = oldPrice;
        this.materialCost = materialCost;
        this.stock = stock;
        this.lowStockAlert = lowStockAlert;
        this.allowBackorder = allowBackorder;
        this.status = status;
        this.isNew = isNew;
        this.isFeatured = isFeatured;
        this.isCustomizable = isCustomizable;
        this.material = material;
        this.printHours = printHours;
        this.productionDays = productionDays;
        this.weightG = weightG;
        this.shippingWeightG = shippingWeightG;
        this.dimensions = dimensions;
    }

    //-----------Setters & Getters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Integer categoryId) {
        this.categoryId = categoryId;
    }

    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSlug() {
        return slug;
    }

    public void setSlug(String slug) {
        this.slug = slug;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public BigDecimal getOldPrice() {
        return oldPrice;
    }

    public void setOldPrice(BigDecimal oldPrice) {
        this.oldPrice = oldPrice;
    }

    public BigDecimal getMaterialCost() {
        return materialCost;
    }

    public void setMaterialCost(BigDecimal materialCost) {
        this.materialCost = materialCost;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    public Integer getLowStockAlert() {
        return lowStockAlert;
    }

    public void setLowStockAlert(Integer lowStockAlert) {
        this.lowStockAlert = lowStockAlert;
    }

    public Boolean getAllowBackorder() {
        return allowBackorder;
    }

    public void setAllowBackorder(Boolean allowBackorder) {
        this.allowBackorder = allowBackorder;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Boolean getNew() {
        return isNew;
    }

    public void setNew(Boolean aNew) {
        isNew = aNew;
    }

    public Boolean getFeatured() {
        return isFeatured;
    }

    public void setFeatured(Boolean featured) {
        isFeatured = featured;
    }

    public Boolean getCustomizable() {
        return isCustomizable;
    }

    public void setCustomizable(Boolean customizable) {
        isCustomizable = customizable;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public BigDecimal getPrintHours() {
        return printHours;
    }

    public void setPrintHours(BigDecimal printHours) {
        this.printHours = printHours;
    }

    public Integer getProductionDays() {
        return productionDays;
    }

    public void setProductionDays(Integer productionDays) {
        this.productionDays = productionDays;
    }

    public Integer getWeightG() {
        return weightG;
    }

    public void setWeightG(Integer weightG) {
        this.weightG = weightG;
    }

    public Integer getShippingWeightG() {
        return shippingWeightG;
    }

    public void setShippingWeightG(Integer shippingWeightG) {
        this.shippingWeightG = shippingWeightG;
    }

    public String getDimensions() {
        return dimensions;
    }

    public void setDimensions(String dimensions) {
        this.dimensions = dimensions;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

//---- to String---

    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", categoryId=" + categoryId +
                ", sku='" + sku + '\'' +
                ", name='" + name + '\'' +
                ", slug='" + slug + '\'' +
                ", description='" + description + '\'' +
                ", price=" + price +
                ", oldPrice=" + oldPrice +
                ", materialCost=" + materialCost +
                ", stock=" + stock +
                ", lowStockAlert=" + lowStockAlert +
                ", allowBackorder=" + allowBackorder +
                ", status='" + status + '\'' +
                ", isNew=" + isNew +
                ", isFeatured=" + isFeatured +
                ", isCustomizable=" + isCustomizable +
                ", material='" + material + '\'' +
                ", printHours=" + printHours +
                ", productionDays=" + productionDays +
                ", weightG=" + weightG +
                ", shippingWeightG=" + shippingWeightG +
                ", dimensions='" + dimensions + '\'' +
                ", createdAt=" + createdAt +
                '}';
    }


}
