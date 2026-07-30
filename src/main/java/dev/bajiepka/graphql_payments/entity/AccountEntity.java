package dev.bajiepka.graphql_payments.entity;

import dev.bajiepka.graphql_payments.entity.base.BaseEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "account")
@NoArgsConstructor
@Getter
@Setter
public class AccountEntity extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "client_id")
    private ClientEntity client;

    private BigDecimal balance;

    public static AccountEntity newAccount(ClientEntity client) {

        var now = Instant.now();
        var account = new AccountEntity();
        account.setCreatedAt(now);
        account.setUpdatedAt(now);
        account.setClient(client);
        account.setBalance(BigDecimal.valueOf(0.00));

        return account;
    }
}
