package org.formation.projet_aziaka_christian.application.port.in;

import org.formation.projet_aziaka_christian.domain.model.Account;

import java.util.List;
import java.util.Optional;

public interface AccountUseCase {

    Account createAccount(Long clientId, Account account);

    List<Account> getAccountsByClientId(Long clientId);

    Optional<Account> findById(Long id);

    Account save(Account account);

    Account credit(Long accountId, double amount);
    Account debit(Long accountId, double amount);
    Account transfer(Long fromId, Long toId, double amount);
    Account findByAccountNumber(String accountNumber);
    Account advisorTransfer(Long advisorId, Long fromId, Long toId, double amount);

}
