package dev.bajiepka.graphql_payments.config.scalar;

import graphql.GraphQLContext;
import graphql.schema.Coercing;
import graphql.schema.CoercingSerializeException;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.time.Instant;
import java.util.Locale;

public class InstantCoercing implements Coercing<Instant, String> {

    @Override
    public @Nullable String serialize(
            @NonNull final Object dataFetcherResult,
            @NonNull final GraphQLContext graphQLContext,
            @NonNull final Locale locale
    ) throws CoercingSerializeException {
        return dataFetcherResult.toString();
    }
}
