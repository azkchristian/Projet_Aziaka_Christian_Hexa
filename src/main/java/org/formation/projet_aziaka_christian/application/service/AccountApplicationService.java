package org.formation.projet_aziaka_christian.application.service;

import lombok.RequiredArgsConstructor;
import org.formation.projet_aziaka_christian.domain.exception.DomainException;
import org.formation.projet_aziaka_christian.domain.port.in.AccountUseCase;
import org.formation.projet_aziaka_christian.domain.port.out.AccountPersistencePort;
import org.formation.projet_aziaka_christian.domain.port.out.ClientPersistencePort;
import org.formation.projet_aziaka_christian.domain.model.Account;
import org.formation.projet_aziaka_christian.domain.model.AccountType;
import org.formation.projet_aziaka_christian.domain.model.Client;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AccountApplicationService implements AccountUseCase {

    private final AccountPersistencePort accountPersistencePort;
    private final ClientPersistencePort clientPersistencePort;

    @Override
    public Account findByAccountNumber(String accountNumber) {
        return accountPersistencePort.findByAccountNumber(accountNumber);
    }

    @Override
    public Account createAccount(Long clientId, Account account) {
        Account existing = accountPersistencePort.findByAccountNumber(account.getAccountNumber());
        if (existing != null) {
            throw new DomainException("Account number already exists: " + account.getAccountNumber());
        }

        Client client = clientPersistencePort.findById(clientId)
                .orElseThrow(() -> new DomainException("Client not found with id: " + clientId));

        if (account.getType() == AccountType.CURRENT) {
            account.setOverdraftLimit(BigDecimal.valueOf(1000));
            account.setInterestRate(null);
        }

        if (account.getType() == AccountType.SAVINGS) {
            account.setOverdraftLimit(null);
            account.setInterestRate(null);
        }

        account.setClient(client);
        account.setOpeningDate(LocalDate.now());
        return accountPersistencePort.save(account);
    }

    @Override
    public Account credit(Long accountId, double amount) {
        Account account = accountPersistencePort.findById(accountId)
                .orElseThrow(() -> new DomainException("No accoutn with ID: " + accountId));

        account.setBalance(account.getBalance().add(BigDecimal.valueOf(amount)));
        return accountPersistencePort.save(account);
    }

    @Override
    public Account debit(Long accountId, double amount) {
        Account account = accountPersistencePort.findById(accountId)
                .orElseThrow(() -> new DomainException("Account not found with id: " + accountId));

        double balance = account.getBalance().doubleValue();
        double newBalance = balance - amount;

        if (account.getType() == AccountType.CURRENT) {
            double overdraft = 0;
            if (account.getOverdraftLimit() != null) {
                overdraft = account.getOverdraftLimit().doubleValue();
            }

                if (newBalance < -overdraft) {
                    throw new DomainException("Overdraft limit exceeded for account: " + accountId);
                }

            account.setBalance(BigDecimal.valueOf(newBalance));
            return accountPersistencePort.save(account);
        } else if (account.getType() == AccountType.SAVINGS) {
                if (newBalance < 0) {
                    throw new DomainException("Savings accounts cannot go negative: " + accountId);
                }

            account.setBalance(BigDecimal.valueOf(newBalance));
            return accountPersistencePort.save(account);
        }

        throw new DomainException("Unknown account type for account: " + accountId);
    }

    @Override
    public Account advisorTransfer(Long advisorId, Long fromId, Long toId, double amount) {
        Account from = accountPersistencePort.findById(fromId)
                .orElseThrow(() -> new DomainException("Account not found: " + fromId));

        Account to = accountPersistencePort.findById(toId)
                .orElseThrow(() -> new DomainException("Account not found: " + toId));

        if (from.getClient().getAdvisor() == null ||
                !from.getClient().getAdvisor().getId().equals(advisorId)) {
            throw new DomainException("Advisor not allowed for this source account");
        }

        if (to.getClient().getAdvisor() == null ||
                !to.getClient().getAdvisor().getId().equals(advisorId)) {
            throw new DomainException("Advisor not allowed for this target account");
        }

        debit(fromId, amount);
        return credit(toId, amount);
    }

    @Override
    public List<Account> getAccountsByClientId(Long clientId) {
        Client client = clientPersistencePort.findById(clientId)
                .orElseThrow(() -> new DomainException("No client with ID:" + clientId));
        return client.getAccounts();
    }

    @Override
    public Optional<Account> findById(Long id) {
        return accountPersistencePort.findById(id);
    }

    @Override
    public Account save(Account account) {
        return accountPersistencePort.save(account);
    }

    @Override
    public Account transfer(Long transfererId, Long receiverId, double amount) {
        if (transfererId.equals(receiverId)) {
            throw new DomainException("Cannot transfer balance to the same account");
        }

        Account transferer = accountPersistencePort.findById(transfererId)
                .orElseThrow(() -> new DomainException("Account not found with id: " + transfererId));

        Account receiver = accountPersistencePort.findById(receiverId)
                .orElseThrow(() -> new DomainException("Account not found with id: " + receiverId));

        double sourceBalance = transferer.getBalance().doubleValue();
        double newBalance = sourceBalance - amount;

        if (transferer.getType() == AccountType.CURRENT) {
            double overdraft = transferer.getOverdraftLimit().doubleValue();
                if (newBalance < -overdraft) {
                    throw new DomainException("Overdraft limit exceeded for account: " + transfererId);
                }
            transferer.setBalance(BigDecimal.valueOf(newBalance));
        } else if (transferer.getType() == AccountType.SAVINGS) {
                if (newBalance < 0) {
                    throw new DomainException("Savings accounts cannot go negative: " + transfererId);
                }
            transferer.setBalance(BigDecimal.valueOf(newBalance));
        }

        receiver.setBalance(receiver.getBalance().add(BigDecimal.valueOf(amount)));

        accountPersistencePort.save(transferer);
        return accountPersistencePort.save(receiver);
    }
}
