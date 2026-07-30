package dev.bajiepka.graphql_payments.model;

import lombok.Builder;

@Builder
public record AccountResponse(
        Account account
) {

    public static AccountResponse from(Account account) {
        return AccountResponse.builder()
                .account(account)
                .build();
    }
}
