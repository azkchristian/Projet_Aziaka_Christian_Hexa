package org.formation.projet_aziaka_christian.infrastructure.persistence.jpa;

import org.formation.projet_aziaka_christian.domain.model.Advisor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdvisorJpaRepository extends JpaRepository<Advisor, Long> {
}
