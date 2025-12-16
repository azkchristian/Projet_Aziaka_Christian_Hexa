package org.formation.projet_aziaka_christian.domain.port.in;

import org.formation.projet_aziaka_christian.domain.model.Client;

import java.util.List;
public interface ClientUseCase {

    List<Client> findAll();

    Client findById(Long id);

    Client save(Client client);

    void deleteById(Long id);
}
