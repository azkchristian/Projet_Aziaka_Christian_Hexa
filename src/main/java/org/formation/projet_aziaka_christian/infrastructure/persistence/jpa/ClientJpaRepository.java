package org.formation.projet_aziaka_christian.infrastructure.persistence.jpa;

import org.formation.projet_aziaka_christian.domain.model.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientJpaRepository extends JpaRepository<Client, Long> {
    Client findByFirstNameAndLastName(String firstName, String lastName);
}
