package dev.bajiepka.graphql_payments.repository;

import dev.bajiepka.graphql_payments.entity.ClientEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ClientRepository extends JpaRepository<ClientEntity, UUID> {
}
