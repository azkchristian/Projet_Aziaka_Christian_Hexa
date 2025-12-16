package org.formation.projet_aziaka_christian.infrastructure.persistence.jpa;

import org.formation.projet_aziaka_christian.domain.model.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountJpaRepository extends JpaRepository<Account, Long> {
    Account findByAccountNumber(String accountNumber);

}
