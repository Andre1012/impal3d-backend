package com.impal3d.ecommerce.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity

// Nombre de la tabla en MySQL
@Table(name = "order_status_history")
public class OrderStatusHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // Identificador del pedido
    @Column(name = "order_id", nullable = false)
    private Integer orderId;

    // Identificador del estado
    @Column(name = "status_id", nullable = false)
    private Integer statusId;

    // Usuario que realizó el cambio
    @Column(name = "changed_by")
    private Integer changedBy;

    // Fecha y hora del cambio
    @Column(name = "created_at")
    private LocalDateTime createdAt;


    // Constructor vacío requerido por JPA
    public OrderStatusHistory() {
    }


    // Constructor con parámetros
    public OrderStatusHistory(Integer orderId,
                              Integer statusId,
                              Integer changedBy) {

        this.orderId = orderId;
        this.statusId = statusId;
        this.changedBy = changedBy;
    }


    // Asigna la fecha antes de guardar el historial
    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
    }


    // Getters

    public Integer getId() {
        return id;
    }

    public Integer getOrderId() {
        return orderId;
    }

    public Integer getStatusId() {
        return statusId;
    }

    public Integer getChangedBy() {
        return changedBy;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }


    // Setters

    public void setOrderId(Integer orderId) {
        this.orderId = orderId;
    }

    public void setStatusId(Integer statusId) {
        this.statusId = statusId;
    }

    public void setChangedBy(Integer changedBy) {
        this.changedBy = changedBy;
    }

}