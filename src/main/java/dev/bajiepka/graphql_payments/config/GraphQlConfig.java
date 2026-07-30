package dev.bajiepka.graphql_payments.config;

import dev.bajiepka.graphql_payments.config.scalar.InstantCoercing;
import graphql.scalars.ExtendedScalars;
import graphql.schema.GraphQLScalarType;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.graphql.execution.RuntimeWiringConfigurer;

@Configuration
public class GraphQlConfig {

    @Bean
    public RuntimeWiringConfigurer runtimeWiringConfigurer() {

        return wiringBuilder -> wiringBuilder
                .scalar(GraphQLScalarType.newScalar()
                        .name("Instant")
                        .description("Instant date-time scalar")
                        .coercing(new InstantCoercing())
                        .build())
                .scalar(ExtendedScalars.UUID);
    }
}
