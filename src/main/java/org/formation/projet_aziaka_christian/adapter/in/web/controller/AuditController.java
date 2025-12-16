package org.formation.projet_aziaka_christian.adapter.in.web.controller;

import lombok.RequiredArgsConstructor;
import org.formation.projet_aziaka_christian.adapter.in.web.dto.AccountDTO;
import org.formation.projet_aziaka_christian.adapter.in.web.mapper.AccountMapper;
import org.formation.projet_aziaka_christian.domain.port.in.AuditUseCase;
import org.formation.projet_aziaka_christian.domain.model.Account;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/audit")
public class AuditController {

    private final AuditUseCase auditUseCase;

    @GetMapping("/total")
    public ResponseEntity<?> getTotalBalance() {
        return ResponseEntity.ok(auditUseCase.getTotalBalance());
    }

    @GetMapping("/positive/count")
    public ResponseEntity<?> getPositiveCount() {
        return ResponseEntity.ok(auditUseCase.countPositiveAccounts());
    }

    @GetMapping("/negative/count")
    public ResponseEntity<?> getNegativeCount() {
        return ResponseEntity.ok(auditUseCase.countNegativeAccounts());
    }

    @GetMapping("/positive")
    public ResponseEntity<?> getPositiveAccounts() {
        List<Account> accounts = auditUseCase.getPositiveAccounts();
        List<AccountDTO> result = new ArrayList<>();
        for (Account a : accounts) {
            result.add(AccountMapper.toDTO(a));
        }
        return ResponseEntity.ok(result);
    }

    @GetMapping("/negative")
    public ResponseEntity<?> getNegativeAccounts() {
        List<Account> accounts = auditUseCase.getNegativeAccounts();
        List<AccountDTO> result = new ArrayList<>();
        for (Account a : accounts) {
            result.add(AccountMapper.toDTO(a));
        }
        return ResponseEntity.ok(result);
    }
}
