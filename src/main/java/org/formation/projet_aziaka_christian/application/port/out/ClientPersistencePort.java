package org.formation.projet_aziaka_christian.application.port.out;

import org.formation.projet_aziaka_christian.domain.model.Client;

import java.util.List;
import java.util.Optional;

public interface ClientPersistencePort {

    List<Client> findAll();

    Optional<Client> findById(Long id);

    Client save(Client client);

    void deleteById(Long id);
}
