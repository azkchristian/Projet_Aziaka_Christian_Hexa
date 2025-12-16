package org.formation.projet_aziaka_christian.adapter.in.web.controller;

import lombok.RequiredArgsConstructor;
import org.formation.projet_aziaka_christian.adapter.in.web.dto.AdvisorDTO;
import org.formation.projet_aziaka_christian.adapter.in.web.dto.ClientDTO;
import org.formation.projet_aziaka_christian.adapter.in.web.mapper.AccountMapper;
import org.formation.projet_aziaka_christian.adapter.in.web.mapper.AdvisorMapper;
import org.formation.projet_aziaka_christian.adapter.in.web.mapper.ClientMapper;
import org.formation.projet_aziaka_christian.domain.port.in.AccountUseCase;
import org.formation.projet_aziaka_christian.domain.port.in.AdvisorUseCase;
import org.formation.projet_aziaka_christian.domain.port.in.ClientUseCase;
import org.formation.projet_aziaka_christian.domain.model.Account;
import org.formation.projet_aziaka_christian.domain.model.Advisor;
import org.formation.projet_aziaka_christian.domain.model.Client;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/advisors")
public class AdvisorController {

    private final AdvisorUseCase advisorUseCase;
    private final AccountUseCase accountUseCase;
    private final ClientUseCase clientUseCase;

    @GetMapping("/{id}/clients")
    public ResponseEntity<?> getClients(@PathVariable Long id) {
        try {
            List<Client> clients = advisorUseCase.getClientsForAdvisor(id);
            List<ClientDTO> result = new ArrayList<>();
            for (Client c : clients) {
                result.add(ClientMapper.toDTO(c));
            }
            return ResponseEntity.ok(result);
        } catch (RuntimeException e) {
            return ResponseEntity.status(404).body(e.getMessage());
        }
    }
    @PostMapping("/{advisorId}/transfer")
    public ResponseEntity<?> advisorTransfer(
            @PathVariable Long advisorId,
            @RequestParam Long fromAccountId,
            @RequestParam Long toAccountId,
            @RequestParam double amount
    ) {
        try {
            return ResponseEntity.ok(
                    AccountMapper.toDTO(accountUseCase.advisorTransfer(advisorId, fromAccountId, toAccountId, amount))
            );
        } catch (RuntimeException e) {
            return ResponseEntity.status(400).body(e.getMessage());
        }
    }
    @PostMapping
    public ResponseEntity<?> create(@RequestBody Advisor advisor) {
        Advisor saved = advisorUseCase.createAdvisor(advisor);
        return ResponseEntity.ok(AdvisorMapper.toDTO(saved));
    }

    @PutMapping("/{advisorId}/clients/{clientId}")
    public ResponseEntity<?> updateClient(
            @PathVariable Long advisorId,
            @PathVariable Long clientId,
            @RequestBody Client updated
    ) {
        try {
            Client client = clientUseCase.findById(clientId);

            if (client.getAdvisor() == null || !client.getAdvisor().getId().equals(advisorId)) {
                return ResponseEntity.status(403).body("Advisor not allowed");
            }

            client.setFirstName(updated.getFirstName());
            client.setLastName(updated.getLastName());
            client.setCity(updated.getCity());
            client.setAddress(updated.getAddress());
            client.setZipCode(updated.getZipCode());

            Client saved = clientUseCase.save(client);
            return ResponseEntity.ok(saved);

        } catch (RuntimeException e) {
            return ResponseEntity.status(400).body(e.getMessage());
        }
    }


    @GetMapping
    public ResponseEntity<?> list() {
        List<Advisor> advisors = advisorUseCase.findAll();
        List<AdvisorDTO> result = new ArrayList<>();
        for (Advisor a : advisors) {
            result.add(AdvisorMapper.toDTO(a));
        }
        return ResponseEntity.ok(result);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> get(@PathVariable Long id) {
        try {
            Advisor advisor = advisorUseCase.findById(id);
            return ResponseEntity.ok(AdvisorMapper.toDTO(advisor));
        } catch (RuntimeException e) {
            return ResponseEntity.status(404).body(e.getMessage());
        }
    }

    @DeleteMapping("/{advisorId}/clients/{clientId}")
    public ResponseEntity<?> advisorDeleteClient(
            @PathVariable Long advisorId,
            @PathVariable Long clientId
    ) {
        try {
            Client client = clientUseCase.findById(clientId);

            if (client.getAdvisor() == null || !client.getAdvisor().getId().equals(advisorId)) {
                return ResponseEntity.status(403).body("Advisor not allowed");
            }

            boolean hasNonZeroBalance = false;

            for (Account a : client.getAccounts()) {
                double bal = a.getBalance().doubleValue();
                if (bal != 0) {
                    hasNonZeroBalance = true;
                    break;
                }
            }

            if (hasNonZeroBalance) {
                return ResponseEntity.status(400).body("please empty client account then delete it");
            }

            clientUseCase.deleteById(clientId);
            return ResponseEntity.noContent().build();

        } catch (RuntimeException e) {
            return ResponseEntity.status(400).body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        try {
            advisorUseCase.deleteById(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.status(404).body(e.getMessage());
        }
    }
}
