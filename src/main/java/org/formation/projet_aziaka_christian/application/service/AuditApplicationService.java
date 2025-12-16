package org.formation.projet_aziaka_christian.application.service;

import lombok.RequiredArgsConstructor;
import org.formation.projet_aziaka_christian.application.port.in.AuditUseCase;
import org.formation.projet_aziaka_christian.application.port.out.AccountPersistencePort;
import org.formation.projet_aziaka_christian.domain.model.Account;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AuditApplicationService implements AuditUseCase {

    private final AccountPersistencePort accountPersistencePort;

    @Override
    public double getTotalBalance() {
        double total = 0;
        for (Account account : accountPersistencePort.findAll()) {
            total += account.getBalance().doubleValue();
        }
        return total;
    }

    @Override
    public long countPositiveAccounts() {
        long count = 0;
        for (Account account : accountPersistencePort.findAll()) {
            if (account.getBalance().doubleValue() > 0) {
                count++;
            }
        }
        return count;
    }

    @Override
    public long countNegativeAccounts() {
        long count = 0;
        for (Account account : accountPersistencePort.findAll()) {
            if (account.getBalance().doubleValue() < 0) {
                count++;
            }
        }
        return count;
    }

    @Override
    public List<Account> getPositiveAccounts() {
        return accountPersistencePort.findAll()
                .stream()
                .filter(a -> a.getBalance().doubleValue() > 0)
                .toList();
    }

    @Override
    public List<Account> getNegativeAccounts() {
        return accountPersistencePort.findAll()
                .stream()
                .filter(a -> a.getBalance().doubleValue() < 0)
                .toList();
    }
}
