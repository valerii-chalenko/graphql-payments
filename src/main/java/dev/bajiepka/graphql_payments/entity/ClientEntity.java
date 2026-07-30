package dev.bajiepka.graphql_payments.entity;

import dev.bajiepka.graphql_payments.entity.base.BaseEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "client")
@NoArgsConstructor
@Getter
@Setter
public class ClientEntity extends BaseEntity {

    private String name;

    @OneToMany(fetch = FetchType.EAGER)
    @JoinColumn(name = "client_id")
    private List<AccountEntity> accounts = new ArrayList<>();

    public static ClientEntity newClient(String name) {

        var now = Instant.now();

        var client = new ClientEntity();
        client.setName(name);
        client.setCreatedAt(now);
        client.setUpdatedAt(now);

        return client;
    }
}
