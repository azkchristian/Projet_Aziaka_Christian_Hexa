package org.formation.projet_aziaka_christian.application.service;

import lombok.RequiredArgsConstructor;
import org.formation.projet_aziaka_christian.domain.exception.DomainException;
import org.formation.projet_aziaka_christian.domain.port.in.AdvisorUseCase;
import org.formation.projet_aziaka_christian.domain.port.out.AdvisorPersistencePort;
import org.formation.projet_aziaka_christian.domain.model.Advisor;
import org.formation.projet_aziaka_christian.domain.model.Client;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AdvisorApplicationService implements AdvisorUseCase {

    private final AdvisorPersistencePort advisorPersistencePort;

    @Override
    public Advisor createAdvisor(Advisor advisor) {
        return advisorPersistencePort.save(advisor);
    }

    @Override
    public List<Advisor> findAll() {
        return advisorPersistencePort.findAll();
    }

    @Override
    public Advisor findById(Long id) {
        return advisorPersistencePort.findById(id)
                .orElseThrow(() -> new DomainException("Advisor not found with id " + id));
    }

    @Override
    public List<Client> getClientsForAdvisor(Long advisorId) {
        Advisor advisor = advisorPersistencePort.findById(advisorId)
                .orElseThrow(() -> new DomainException("Advisor not found with id: " + advisorId));
        return advisor.getClients();
    }

    @Override
    public void deleteById(Long id) {
        boolean exists = advisorPersistencePort.existsById(id);
        if (!exists) {
            throw new DomainException("Advisor not found with id " + id);
        }
        advisorPersistencePort.deleteById(id);
    }
}
