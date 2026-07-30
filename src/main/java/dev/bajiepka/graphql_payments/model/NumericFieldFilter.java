package dev.bajiepka.graphql_payments.model;

import java.math.BigDecimal;

public record NumericFieldFilter(
        Operator operator,
        BigDecimal value
) {

    public enum Operator {
        EQ("eq"),
        GT("gt"),
        LT("lt"),
        GTE("gte"),
        LTE("lte");

        Operator(final String eq) {

        }
    }
}
