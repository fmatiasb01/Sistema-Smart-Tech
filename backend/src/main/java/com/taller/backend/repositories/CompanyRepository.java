package com.taller.backend.repositories;

import com.taller.backend.models.Company;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository // Le dice a Spring que esto es un componente de acceso a datos
public interface CompanyRepository extends JpaRepository<Company, Long> {
    // <Company, Long> significa:
    // 1. "Este repositorio maneja entidades de tipo Company"
    // 2. "La clave primaria (ID) de Company es de tipo Long"

    // ... ¡Y ya está!

    // Por ahora no necesitamos nada más aquí.
    // JpaRepository nos da MÁGICAMENTE métodos como:
    // - save()       (para crear y actualizar)
    // - findAll()    (para obtener todas las empresas)
    // - findById()   (para buscar una por ID)
    // - deleteById() (para borrar)
}