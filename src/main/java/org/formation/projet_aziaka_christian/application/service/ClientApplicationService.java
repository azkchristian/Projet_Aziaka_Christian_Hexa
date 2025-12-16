package org.formation.projet_aziaka_christian.application.service;

import lombok.RequiredArgsConstructor;
import org.formation.projet_aziaka_christian.domain.exception.DomainException;
import org.formation.projet_aziaka_christian.domain.port.in.ClientUseCase;
import org.formation.projet_aziaka_christian.domain.port.out.ClientPersistencePort;
import org.formation.projet_aziaka_christian.domain.model.Account;
import org.formation.projet_aziaka_christian.domain.model.Client;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClientApplicationService implements ClientUseCase {

    private final ClientPersistencePort clientPersistencePort;

    @Override
    public List<Client> findAll() {
        return clientPersistencePort.findAll();
    }

    @Override
    public Client findById(Long id) {
        return clientPersistencePort.findById(id)
                .orElseThrow(() -> new DomainException("Client not found with id: " + id));
    }

    @Override
    public Client save(Client client) {
        if (client.getId() == null) {
            List<Client> all = clientPersistencePort.findAll();
            for (Client c : all) {
                if (c.getLastName().equalsIgnoreCase(client.getLastName())
                        && c.getFirstName().equalsIgnoreCase(client.getFirstName())) {
                    throw new DomainException("Client already exists : "
                            + client.getFirstName() + " " + client.getLastName());
                }
            }
            return clientPersistencePort.save(client);
        }

        return clientPersistencePort.save(client);
    }

    @Override
    public void deleteById(Long id) {
        Client client = clientPersistencePort.findById(id)
                .orElseThrow(() -> new DomainException("Client not found with id: " + id));

        for (Account account : client.getAccounts()) {
            if (account.getBalance().doubleValue() != 0) {
                throw new DomainException("Cannot delete client: account " + account.getAccountNumber()
                        + " has non-zero balance");
            }
        }

        clientPersistencePort.deleteById(id);
    }
}
