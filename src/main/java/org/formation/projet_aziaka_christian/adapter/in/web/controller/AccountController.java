package org.formation.projet_aziaka_christian.adapter.in.web.controller;

import lombok.RequiredArgsConstructor;
import org.formation.projet_aziaka_christian.adapter.in.web.dto.AccountDTO;
import org.formation.projet_aziaka_christian.adapter.in.web.mapper.AccountMapper;
import org.formation.projet_aziaka_christian.domain.port.in.AccountUseCase;
import org.formation.projet_aziaka_christian.domain.model.Account;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountUseCase accountUseCase;

    @PostMapping("/client/{clientId}")
    public ResponseEntity<?> createAccount(
            @PathVariable Long clientId,
            @RequestBody Account account
    ) {
        try {
            Account created = accountUseCase.createAccount(clientId, account);
            return ResponseEntity.ok(AccountMapper.toDTO(created));
        } catch (RuntimeException e) {

            if (e.getMessage().contains("Client not found")) {
                return ResponseEntity.status(404).body(e.getMessage());
            }

            if (e.getMessage().contains("Account number already exists")) {
                return ResponseEntity.status(400).body(e.getMessage());
            }

            return ResponseEntity.status(400).body(e.getMessage());
        }
    }

    @GetMapping("/client/{clientId}")
    public ResponseEntity<?> listAccounts(@PathVariable Long clientId) {
        try {
            List<Account> accounts = accountUseCase.getAccountsByClientId(clientId);
            List<AccountDTO> result = new ArrayList<>();
            for (Account a : accounts) {
                result.add(AccountMapper.toDTO(a));
            }
            return ResponseEntity.ok(result);
        } catch (RuntimeException e) {

            if (e.getMessage().contains("Client not found")) {
                return ResponseEntity.status(404).body(e.getMessage());
            }

            return ResponseEntity.status(400).body(e.getMessage());
        }
    }

    @PostMapping("/{accountId}/credit")
    public ResponseEntity<?> credit(
            @PathVariable Long accountId,
            @RequestParam double amount
    ) {
        try {
            Account updated = accountUseCase.credit(accountId, amount);
            return ResponseEntity.ok(AccountMapper.toDTO(updated));
        } catch (RuntimeException e) {

            if (e.getMessage().contains("not found")) {
                return ResponseEntity.status(404).body(e.getMessage());
            }

            return ResponseEntity.status(400).body(e.getMessage());
        }
    }

    @PostMapping("/{accountId}/debit")
    public ResponseEntity<?> debit(
            @PathVariable Long accountId,
            @RequestParam double amount
    ) {
        try {
            Account updated = accountUseCase.debit(accountId, amount);
            return ResponseEntity.ok(AccountMapper.toDTO(updated));
        } catch (RuntimeException e) {

            if (e.getMessage().contains("not found")) {
                return ResponseEntity.status(404).body(e.getMessage());
            }

            return ResponseEntity.status(400).body(e.getMessage());
        }
    }

    @PostMapping("/transfer")
    public ResponseEntity<?> transfer(
            @RequestParam Long fromId,
            @RequestParam Long toId,
            @RequestParam double amount
    ) {
        try {
            Account receiver = accountUseCase.transfer(fromId, toId, amount);
            return ResponseEntity.ok(AccountMapper.toDTO(receiver));
        } catch (RuntimeException e) {

            if (e.getMessage().contains("not found")) {
                return ResponseEntity.status(404).body(e.getMessage());
            }

            return ResponseEntity.status(400).body(e.getMessage());
        }
    }
}
