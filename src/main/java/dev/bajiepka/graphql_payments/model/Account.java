package dev.bajiepka.graphql_payments.model;

import dev.bajiepka.graphql_payments.entity.AccountEntity;
import lombok.Builder;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Builder
public record Account(
        UUID id,
        Instant createdAt,
        Instant updatedAt,
        BigDecimal balance
) {

    public static Account from(final AccountEntity entity) {
        return Account.builder()
                .id(entity.getId())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .balance(entity.getBalance())
                .build();
    }
}
