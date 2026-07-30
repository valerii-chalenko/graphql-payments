package dev.bajiepka.graphql_payments.model;

import dev.bajiepka.graphql_payments.entity.ClientEntity;
import lombok.Builder;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Builder
public record Client(
        UUID id,
        Instant createdAt,
        Instant updatedAt,
        String name,
        List<Account> accounts
) {
    public static Client from(ClientEntity entity) {
        return Client.builder()
                .id(entity.getId())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .name(entity.getName())
                .accounts(entity.getAccounts().stream()
                        .map(Account::from)
                        .toList())
                .build();
    }
}
