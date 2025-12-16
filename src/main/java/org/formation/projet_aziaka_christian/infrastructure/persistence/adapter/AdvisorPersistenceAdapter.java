package org.formation.projet_aziaka_christian.infrastructure.persistence.adapter;

import lombok.RequiredArgsConstructor;
import org.formation.projet_aziaka_christian.application.port.out.AdvisorPersistencePort;
import org.formation.projet_aziaka_christian.domain.model.Advisor;
import org.formation.projet_aziaka_christian.infrastructure.persistence.jpa.AdvisorJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class AdvisorPersistenceAdapter implements AdvisorPersistencePort {

    private final AdvisorJpaRepository advisorJpaRepository;

    @Override
    public Advisor save(Advisor advisor) {
        return advisorJpaRepository.save(advisor);
    }

    @Override
    public List<Advisor> findAll() {
        return advisorJpaRepository.findAll();
    }

    @Override
    public Optional<Advisor> findById(Long id) {
        return advisorJpaRepository.findById(id);
    }

    @Override
    public boolean existsById(Long id) {
        return advisorJpaRepository.existsById(id);
    }

    @Override
    public void deleteById(Long id) {
        advisorJpaRepository.deleteById(id);
    }
}
