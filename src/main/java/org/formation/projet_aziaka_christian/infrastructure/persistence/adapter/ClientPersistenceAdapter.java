package org.formation.projet_aziaka_christian.infrastructure.persistence.adapter;

import lombok.RequiredArgsConstructor;
import org.formation.projet_aziaka_christian.application.port.out.ClientPersistencePort;
import org.formation.projet_aziaka_christian.domain.model.Client;
import org.formation.projet_aziaka_christian.infrastructure.persistence.jpa.ClientJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class ClientPersistenceAdapter implements ClientPersistencePort {

    private final ClientJpaRepository clientJpaRepository;

    @Override
    public List<Client> findAll() {
        return clientJpaRepository.findAll();
    }

    @Override
    public Optional<Client> findById(Long id) {
        return clientJpaRepository.findById(id);
    }

    @Override
    public Client save(Client client) {
        return clientJpaRepository.save(client);
    }

    @Override
    public void deleteById(Long id) {
        clientJpaRepository.deleteById(id);
    }
}
