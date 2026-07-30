package dev.bajiepka.graphql_payments.controller;

import dev.bajiepka.graphql_payments.entity.AccountEntity;
import dev.bajiepka.graphql_payments.model.Account;
import dev.bajiepka.graphql_payments.model.AccountFilter;
import dev.bajiepka.graphql_payments.model.AccountResponse;
import dev.bajiepka.graphql_payments.model.AccountsResponse;
import dev.bajiepka.graphql_payments.repository.AccountRepository;
import dev.bajiepka.graphql_payments.repository.AccountSpecification;
import dev.bajiepka.graphql_payments.repository.ClientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Controller
@RequiredArgsConstructor
public class AccountController {

    private final AccountRepository accountRepository;
    private final ClientRepository clientRepository;

    @QueryMapping
    public AccountsResponse accounts(@Argument AccountFilter filter) {
        return new AccountsResponse(
                accountRepository.findAll(AccountSpecification.byFilter(filter))
                        .stream()
                        .map(Account::from)
                        .toList()
        );
    }

    @QueryMapping
    public AccountResponse account(@Argument UUID id) {
        return accountRepository.findById(id)
                .map(Account::from)
                .map(AccountResponse::from)
                .orElse(null);
    }

    @Transactional
    @MutationMapping
    public AccountResponse createAccount(@Argument UUID clientId) {
        return clientRepository.findById(clientId)
                .map(AccountEntity::newAccount)
                .map(accountRepository::save)
                .map(Account::from)
                .map(AccountResponse::from)
                .orElse(null);
    }

    @Transactional
    @MutationMapping
    public AccountResponse updateAccount(@Argument UUID id, @Argument BigDecimal balance) {
        return accountRepository.findById(id)
                .map(accountEntity -> {
                    accountEntity.setBalance(balance);
                    accountEntity.setUpdatedAt(Instant.now());
                    return accountEntity;
                })
                .map(accountRepository::save)
                .map(Account::from)
                .map(AccountResponse::from)
                .orElse(null);
    }

    @Transactional
    @MutationMapping
    public Boolean deleteAccount(@Argument UUID id) {
        accountRepository.deleteById(id);
        return true;
    }
}
