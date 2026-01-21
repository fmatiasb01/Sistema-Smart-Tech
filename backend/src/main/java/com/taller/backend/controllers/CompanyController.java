package com.taller.backend.controllers;

import com.taller.backend.models.Company;
import com.taller.backend.repositories.CompanyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController // Indica que esta clase es un controlador API REST
@RequestMapping("/api/companies") // Todas las rutas en esta clase empezarán con "/api/companies"
public class CompanyController {

    // --- Inyección de Dependencias ---
    // Le pedimos a Spring que nos "inyecte" (nos pase) una instancia
    // del repositorio que creamos.
    @Autowired
    private CompanyRepository companyRepository;

    // --- 1. OBTENER TODAS las empresas (GET /api/companies) ---
    @GetMapping
    public List<Company> getAllCompanies() {
        // El repositorio hace la magia: SELECT * FROM companies
        return companyRepository.findAll();
    }

    // --- 2. OBTENER UNA empresa por ID (GET /api/companies/1) ---
    @GetMapping("/{id}")
    public ResponseEntity<Company> getCompanyById(@PathVariable Long id) {
        // ResponseEntity nos permite manejar "No Encontrado" (404)
        Optional<Company> company = companyRepository.findById(id);

        if (company.isPresent()) {
            return ResponseEntity.ok(company.get()); // Devuelve 200 OK + la empresa
        } else {
            return ResponseEntity.notFound().build(); // Devuelve 404 Not Found
        }
    }

    // --- 3. CREAR una nueva empresa (POST /api/companies) ---
    @PostMapping
    public ResponseEntity<Company> createCompany(@RequestBody Company company) {
        // @RequestBody convierte el JSON de la petición en un objeto Company
        try {
            Company newCompany = companyRepository.save(company);
            // Devuelve 201 Created + la empresa recién creada
            return ResponseEntity.status(HttpStatus.CREATED).body(newCompany);
        } catch (Exception e) {
            // Manejo de error básico (ej. CUIT duplicado)
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    // --- 4. ACTUALIZAR una empresa (PUT /api/companies/1) ---
    @PutMapping("/{id}")
    public ResponseEntity<Company> updateCompany(@PathVariable Long id, @RequestBody Company companyDetails) {
        Optional<Company> optionalCompany = companyRepository.findById(id);

        if (optionalCompany.isPresent()) {
            Company company = optionalCompany.get();
            // Actualizamos los campos
            company.setName(companyDetails.getName());
            company.setCuit(companyDetails.getCuit());
            company.setAddress(companyDetails.getAddress());
            company.setPhone(companyDetails.getPhone());
            company.setEmail(companyDetails.getEmail());

            // Guardamos los cambios
            Company updatedCompany = companyRepository.save(company);
            return ResponseEntity.ok(updatedCompany); // Devuelve 200 OK
        } else {
            return ResponseEntity.notFound().build(); // Devuelve 404
        }
    }

    // --- 5. BORRAR una empresa (DELETE /api/companies/1) ---
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCompany(@PathVariable Long id) {
        if (companyRepository.existsById(id)) {
            companyRepository.deleteById(id);
            return ResponseEntity.noContent().build(); // Devuelve 204 No Content (Éxito)
        } else {
            return ResponseEntity.notFound().build(); // Devuelve 404
        }
    }
}