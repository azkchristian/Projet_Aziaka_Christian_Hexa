package org.formation.projet_aziaka_christian.application.port.in;

import org.formation.projet_aziaka_christian.domain.model.Account;
import java.util.List;

public interface AuditUseCase {

    double getTotalBalance();

    long countPositiveAccounts();

    long countNegativeAccounts();

    List<Account> getPositiveAccounts();

    List<Account> getNegativeAccounts();
}
