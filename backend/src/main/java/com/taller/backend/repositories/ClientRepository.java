package com.taller.backend.repositories;

import com.taller.backend.models.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClientRepository extends JpaRepository<Client, Long> {
    // <Client, Long> significa:
    // 1. "Este repositorio maneja entidades de tipo Client"
    // 2. "La clave primaria (ID) de Client es de tipo Long"

    // Y al igual que antes, ¡eso es todo!
    // Ya tenemos save(), findAll(), findById(), deleteById()
}