package org.formation.projet_aziaka_christian.infrastructure.persistence.adapter;

import lombok.RequiredArgsConstructor;
import org.formation.projet_aziaka_christian.application.port.out.AccountPersistencePort;
import org.formation.projet_aziaka_christian.domain.model.Account;
import org.formation.projet_aziaka_christian.infrastructure.persistence.jpa.AccountJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class AccountPersistenceAdapter implements AccountPersistencePort {

    private final AccountJpaRepository accountJpaRepository;

    @Override
    public Optional<Account> findById(Long id) {
        return accountJpaRepository.findById(id);
    }

    @Override
    public Account save(Account account) {
        return accountJpaRepository.save(account);
    }

    @Override
    public Account findByAccountNumber(String accountNumber) {
        return accountJpaRepository.findByAccountNumber(accountNumber);
    }

    @Override
    public List<Account> findAll() {
        return accountJpaRepository.findAll();
    }
}
