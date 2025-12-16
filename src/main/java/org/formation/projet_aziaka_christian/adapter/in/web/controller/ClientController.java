package org.formation.projet_aziaka_christian.adapter.in.web.controller;

import lombok.RequiredArgsConstructor;
import org.formation.projet_aziaka_christian.adapter.in.web.dto.ClientDTO;
import org.formation.projet_aziaka_christian.adapter.in.web.mapper.ClientMapper;
import org.formation.projet_aziaka_christian.domain.port.in.AdvisorUseCase;
import org.formation.projet_aziaka_christian.domain.port.in.ClientUseCase;
import org.formation.projet_aziaka_christian.domain.model.Advisor;
import org.formation.projet_aziaka_christian.domain.model.Client;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/clients")
public class ClientController {

    private final ClientUseCase clientUseCase;
    private final AdvisorUseCase advisorUseCase;

    @GetMapping
    public List<ClientDTO> getAllClients() {
        List<ClientDTO> result = new ArrayList<>();
        for (Client c : clientUseCase.findAll()) {
            result.add(ClientMapper.toDTO(c));
        }
        return result;
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getClient(@PathVariable Long id) {
        try {
            Client client = clientUseCase.findById(id);
            return ResponseEntity.ok(ClientMapper.toDTO(client));
        } catch (RuntimeException e) {
            return ResponseEntity.status(404).body(e.getMessage());
        }
    }

    @PostMapping("/{clientId}/advisor/{advisorId}")
    public ResponseEntity<?> assignAdvisor(
            @PathVariable Long clientId,
            @PathVariable Long advisorId
    ) {
        try {
            Client client = clientUseCase.findById(clientId);
            Advisor advisor = advisorUseCase.findById(advisorId);

            if (advisor.getClients().size() >= 10) {
                return ResponseEntity.status(400)
                        .body("This advisor already manages 10 clients.");
            }

            client.setAdvisor(advisor);
            clientUseCase.save(client);

            return ResponseEntity.ok(ClientMapper.toDTO(client));

        } catch (RuntimeException e) {
            return ResponseEntity.status(404).body(e.getMessage());
        }
    }

    @PostMapping
    public ResponseEntity<?> createClient(@RequestBody Client client) {
        try {
            Client saved = clientUseCase.save(client);
            return ResponseEntity.ok(ClientMapper.toDTO(saved));
        } catch (RuntimeException e) {
            if (e.getMessage().contains("Client already exists")) {
                return ResponseEntity.status(400).body(e.getMessage());
            }
            return ResponseEntity.status(400).body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteClient(@PathVariable Long id) {
        try {
            clientUseCase.deleteById(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            if (e.getMessage().contains("not found")) {
                return ResponseEntity.status(404).body(e.getMessage());
            }
            if (e.getMessage().contains("has non-zero balance")) {
                return ResponseEntity.status(400).body(e.getMessage());
            }
            return ResponseEntity.status(400).body(e.getMessage());
        }
    }
}
