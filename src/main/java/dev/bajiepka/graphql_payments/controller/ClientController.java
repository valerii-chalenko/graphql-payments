package dev.bajiepka.graphql_payments.controller;

import dev.bajiepka.graphql_payments.entity.ClientEntity;
import dev.bajiepka.graphql_payments.model.Client;
import dev.bajiepka.graphql_payments.model.ClientResponse;
import dev.bajiepka.graphql_payments.repository.ClientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

@Controller
@RequiredArgsConstructor
public class ClientController {

    private final ClientRepository clientRepository;

    @QueryMapping
    public ClientResponse client(@Argument UUID id) {
        return clientRepository.findById(id)
                .map(Client::from)
                .map(ClientResponse::from)
                .orElse(null);
    }

    @Transactional
    @MutationMapping
    public ClientResponse createClient(@Argument String name) {

        return Optional.of(name)
                .map(ClientEntity::newClient)
                .map(clientRepository::save)
                .map(Client::from)
                .map(ClientResponse::from)
                .orElseThrow();
    }

    @Transactional
    @MutationMapping
    public ClientResponse updateClient(@Argument UUID id, @Argument String name) {
        return clientRepository.findById(id)
                .map(clientEntity -> {
                    clientEntity.setName(name);
                    clientEntity.setUpdatedAt(Instant.now());
                    return clientEntity;
                })
                .map(clientRepository::save)
                .map(Client::from)
                .map(ClientResponse::from)
                .orElse(null);
    }

    @Transactional
    @MutationMapping
    public Boolean deleteClient(@Argument UUID id) {
        clientRepository.deleteById(id);
        return true;
    }
}
