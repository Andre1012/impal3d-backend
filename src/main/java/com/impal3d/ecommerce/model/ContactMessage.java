package com.impal3d.ecommerce.model;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity

//Nombre de la tabla en MySQL
@Table(name = "contact_messages")
public class ContactMessage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "full_name", length = 100, nullable = false)
    private String fullName;

    @Column(length = 100, nullable = false)
    private String email;

    @Column(length = 10)
    private String phone;

    @Column(length = 80, nullable = false)
    private String subject;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String message;

    @Column(nullable = false)
    private Boolean answered = false;

    @Column(name = "created_at")
    private LocalDateTime createdAt;


    // Constructor vacío para crear instancias de nuestra entidad
    public ContactMessage() {
    }

    // Constructor con los datos del cliente
    public ContactMessage(String fullName, String email, String phone, String subject, String message) {
        this.fullName = fullName;
        this.email = email;
        this.phone = phone;
        this.subject = subject;
        this.message = message;

    }

    //Asigna automáticamente la fecha
    @PrePersist
    public void prePersist(){
        this.createdAt = LocalDateTime.now();
    }

    //Getters

    public Integer getId(){
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public String getSubject() {
        return subject;
    }

    public String getMessage() {
        return message;
    }

    public Boolean getAnswered() {
        return answered;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    // Setters


    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setAnswered(Boolean answered) {
        this.answered = answered;
    }
}


