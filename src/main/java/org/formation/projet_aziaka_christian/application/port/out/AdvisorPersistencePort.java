package org.formation.projet_aziaka_christian.application.port.out;

import org.formation.projet_aziaka_christian.domain.model.Advisor;

import java.util.List;
import java.util.Optional;

public interface AdvisorPersistencePort {

    Advisor save(Advisor advisor);

    List<Advisor> findAll();

    Optional<Advisor> findById(Long id);

    boolean existsById(Long id);

    void deleteById(Long id);
}
