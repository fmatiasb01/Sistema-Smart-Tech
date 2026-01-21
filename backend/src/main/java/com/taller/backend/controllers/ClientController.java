package com.taller.backend.controllers;

import com.taller.backend.models.Client;
import com.taller.backend.repositories.ClientRepository;
// Importamos CompanyRepository para poder asignar la empresa
import com.taller.backend.repositories.CompanyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/clients") // La ruta base para este controlador
public class ClientController {

    // Inyectamos ambos repositorios
    @Autowired
    private ClientRepository clientRepository;

    @Autowired
    private CompanyRepository companyRepository; // Necesario para asociar clientes

    // --- 1. OBTENER TODOS los clientes (GET /api/clients) ---
    @GetMapping
    public List<Client> getAllClients() {
        return clientRepository.findAll();
    }

    // --- 2. OBTENER UN cliente por ID (GET /api/clients/1) ---
    @GetMapping("/{id}")
    public ResponseEntity<Client> getClientById(@PathVariable Long id) {
        Optional<Client> client = clientRepository.findById(id);

        if (client.isPresent()) {
            return ResponseEntity.ok(client.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // --- 3. CREAR un nuevo cliente (POST /api/clients) ---
    // Para crear un cliente, podemos recibir el ID de la empresa (si existe)
    // junto con los datos del cliente.
    // Una forma simple es recibir el objeto cliente completo.
    @PostMapping
    public ResponseEntity<Client> createClient(@RequestBody Client client) {
        // NOTA: Para que esto funcione, el JSON que envíe React debe tener
        // un objeto "company" con solo el "id". Ej: { "fullName": "...", "company": { "id": 1 } }
        // Spring JPA es lo suficientemente inteligente para manejar esta asociación.

        try {
            Client newClient = clientRepository.save(client);
            return ResponseEntity.status(HttpStatus.CREATED).body(newClient);
        } catch (Exception e) {
            // Error (ej. DNI duplicado)
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    // --- 4. ACTUALIZAR un cliente (PUT /api/clients/1) ---
    @PutMapping("/{id}")
    public ResponseEntity<Client> updateClient(@PathVariable Long id, @RequestBody Client clientDetails) {
        Optional<Client> optionalClient = clientRepository.findById(id);

        if (optionalClient.isPresent()) {
            Client client = optionalClient.get();
            client.setFullName(clientDetails.getFullName());
            client.setDni(clientDetails.getDni());
            client.setAddress(clientDetails.getAddress());
            client.setPhone(clientDetails.getPhone());
            client.setEmail(clientDetails.getEmail());

            // Actualizamos la empresa asociada
            client.setCompany(clientDetails.getCompany());

            Client updatedClient = clientRepository.save(client);
            return ResponseEntity.ok(updatedClient);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // --- 5. BORRAR un cliente (DELETE /api/clients/1) ---
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteClient(@PathVariable Long id) {
        if (clientRepository.existsById(id)) {
            clientRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}