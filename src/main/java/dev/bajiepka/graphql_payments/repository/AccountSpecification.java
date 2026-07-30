package dev.bajiepka.graphql_payments.repository;

import dev.bajiepka.graphql_payments.entity.AccountEntity;
import dev.bajiepka.graphql_payments.model.AccountFilter;
import dev.bajiepka.graphql_payments.model.NumericFieldFilter.Operator;
import jakarta.persistence.criteria.Predicate;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class AccountSpecification {

    private static final String BALANCE_COLUMN = "balance";

    public static Specification<AccountEntity> byFilter(AccountFilter filter) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (filter.balance() == null) {
                return null;
            }

            var key = filter.balance().operator();
            var value = filter.balance().value();

            if (Operator.EQ.equals(key)) {
                predicates.add(cb.equal(root.get(BALANCE_COLUMN), value));
            }
            if (Operator.GT.equals(key)) {
                predicates.add(cb.greaterThan(root.get(BALANCE_COLUMN), value));
            }
            if (Operator.LT.equals(key)) {
                predicates.add(cb.lessThan(root.get(BALANCE_COLUMN), value));
            }
            if (Operator.GTE.equals(key)) {
                predicates.add(cb.greaterThanOrEqualTo(root.get(BALANCE_COLUMN), value));
            }
            if (Operator.LTE.equals(key)) {
                predicates.add(cb.lessThanOrEqualTo(root.get(BALANCE_COLUMN), value));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
