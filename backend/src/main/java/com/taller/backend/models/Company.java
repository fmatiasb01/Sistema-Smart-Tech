package com.taller.backend.models;

import jakarta.persistence.*; // Importa las anotaciones de JPA
import java.time.LocalDateTime;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

@Entity // Le dice a Spring que esta clase es una tabla de la DB
@Table(name = "companies") // Le dice que la tabla se llama "companies"
public class Company {

    @Id // Marca esta propiedad como la Clave Primaria (PK)
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Le dice a Postgres que genere el ID automáticamente
    private Long id;

    @Column(nullable = false) // No puede ser nulo
    private String name;

    @Column(unique = true) // No puede haber dos CUITs iguales
    private String cuit;

    private String address;
    private String phone;
    private String email;
    private boolean active = true;
    // --- Columnas de Auditoría ---

    @CreationTimestamp // Se llena automáticamente al crear
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp // Se actualiza automáticamente al modificar
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // --- Constructores ---
    public Company() {
    }
    public Company(String name, String cuit, String address, String phone, String email) {
        this.name = name;
        this.cuit = cuit;
        this.address = address;
        this.phone = phone;
        this.email = email;
    }

    // --- Getters y Setters ---

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCuit() {
        return cuit;
    }

    public void setCuit(String cuit) {
        this.cuit = cuit;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
    public boolean isActive() {
        return active;
    }
    public void setActive(boolean active) {
        this.active = active;
    }
}