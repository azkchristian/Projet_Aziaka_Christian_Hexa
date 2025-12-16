package org.formation.projet_aziaka_christian.application.port.out;

import org.formation.projet_aziaka_christian.domain.model.Account;

import java.util.List;
import java.util.Optional;

public interface AccountPersistencePort {

    Optional<Account> findById(Long id);

    Account save(Account account);

    Account findByAccountNumber(String accountNumber);

    List<Account> findAll();
}
