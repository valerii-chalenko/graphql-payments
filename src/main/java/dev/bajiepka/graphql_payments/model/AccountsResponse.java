package dev.bajiepka.graphql_payments.model;

import lombok.Builder;

import java.util.List;

@Builder
public record AccountsResponse(
        List<Account> accounts
) {

    public static AccountsResponse from(List<Account> accounts) {
        return AccountsResponse.builder()
                .accounts(accounts)
                .build();
    }
}
