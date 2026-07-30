package dev.bajiepka.graphql_payments.model;

import lombok.Builder;

@Builder
public record ClientResponse(
        Client client
) {

    public static ClientResponse from(Client client) {
        return ClientResponse.builder()
                .client(client)
                .build();
    }
}
