package com.impal3d.ecommerce.model;

import java.math.BigDecimal;

import jakarta.persistence.*;

// Entidad que representa la tabla order_items (productos dentro de un pedido)
@Entity
@Table(name = "order_items")
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "order_id", nullable = false)
    private Long orderId;

    @Column(name = "product_id", nullable = false)
    private Long productId;

    // Puede ser null si el producto no tiene variante
    @Column(name = "variant_id")
    private Long variantId;

    // Copia del nombre del producto al momento de la compra
    @Column(name = "product_name", nullable = false, length = 100)
    private String productName;

    @Column(name = "variant_name", length = 80)
    private String variantName;

    // Precio unitario al momento de la compra
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @Column(nullable = false)
    private Integer quantity;

    public OrderItem() {

    }

    public OrderItem(
            Long orderId,
            Long productId,
            Long variantId,
            String productName,
            String variantName,
            BigDecimal price,
            Integer quantity
    ) {
        this.orderId = orderId;
        this.productId = productId;
        this.variantId = variantId;
        this.productName = productName;
        this.variantName = variantName;
        this.price = price;
        this.quantity = quantity;
    }

    //-----------Setters & Getters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public Long getVariantId() {
        return variantId;
    }

    public void setVariantId(Long variantId) {
        this.variantId = variantId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getVariantName() {
        return variantName;
    }

    public void setVariantName(String variantName) {
        this.variantName = variantName;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    //---- to String---

    @Override
    public String toString() {
        return "OrderItem{" +
                "id=" + id +
                ", orderId=" + orderId +
                ", productId=" + productId +
                ", variantId=" + variantId +
                ", productName='" + productName + '\'' +
                ", variantName='" + variantName + '\'' +
                ", price=" + price +
                ", quantity=" + quantity +
                '}';
    }
}
