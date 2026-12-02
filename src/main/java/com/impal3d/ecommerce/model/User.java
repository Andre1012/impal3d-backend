package com.impal3d.ecommerce.model;

import jakarta.persistence.*;
import java.sql.Timestamp;
import java.time.LocalDateTime;

@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "full_name", nullable = false, length = 100)
    private String fullName;

    @Column(nullable = false, unique = true, length = 100)
    private String email;

    @Column(name = "password_hash", length = 255)
    private String passwordHash;

    @Column(length = 10)
    private String phone;

    @Column(name = "role_id", nullable = false)
    private Integer roleId = 1;

    @Column(name = "accepts_offers")
    private Boolean acceptsOffers = false;

    @Column(nullable = false)
    private Boolean active = true;

    @Column(name = "reset_token", length = 100)
    private String resetToken;

    @Column(name = "reset_expires")
    private LocalDateTime resetExpires;

    @Column(name = "created_at", insertable = false, updatable = false)
    private Timestamp createdAt;

    public User() {
    }

    // Getters and Setters


    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public Integer getRoleId() {
        return roleId;
    }

    public void setRoleId(Integer roleId) {
        this.roleId = roleId;
    }

    public Boolean getAcceptsOffers() {
        return acceptsOffers;
    }

    public void setAcceptsOffers(Boolean acceptsOffers) {
        this.acceptsOffers = acceptsOffers;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    public String getResetToken() {
        return resetToken;
    }

    public void setResetToken(String resetToken) {
        this.resetToken = resetToken;
    }

    public LocalDateTime getResetExpires() {
        return resetExpires;
    }

    public void setResetExpires(LocalDateTime resetExpires) {
        this.resetExpires = resetExpires;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }
}