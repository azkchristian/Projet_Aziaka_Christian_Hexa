package org.formation.projet_aziaka_christian.application.port.in;

import org.formation.projet_aziaka_christian.domain.model.Advisor;
import org.formation.projet_aziaka_christian.domain.model.Client;

import java.util.List;

public interface AdvisorUseCase {

    Advisor createAdvisor(Advisor advisor);

    List<Advisor> findAll();

    Advisor findById(Long id);
    List<Client> getClientsForAdvisor(Long advisorId);

    void deleteById(Long id);
}
