# 💳 GraphQL Payments API

A modern **GraphQL-based payments backend** built with Spring Boot 4, Java 25, and PostgreSQL.
Manage clients and accounts through a clean and expressive GraphQL API.

---

## 🚀 Tech Stack

| Technology | Version |
|---|---|
| Java | 25 |
| Spring Boot | 4.1.0 |
| Spring for GraphQL | included in Boot 4.1.0 |
| Spring Data JPA | included in Boot 4.1.0 |
| PostgreSQL | latest |
| Flyway | included in Boot 4.1.0 |
| Lombok | latest |
| Docker Compose | — |

---

## 📐 GraphQL Schema Overview

### Types

```graphql
type Client {
    id: UUID!
    name: String!
    createdAt: Instant!
    updatedAt: Instant!
    accounts: [Account]
}

type Account {
    id: UUID!
    createdAt: Instant!
    updatedAt: Instant!
    client: Client!
    balance: Float
}

type Transaction {
    id: UUID!
    createdAt: Instant!
    updatedAt: Instant!
    description: String!
    amount: Float!
    account: Account!
    createdBy: Client!
}

type LoyaltyOffer {
    id: UUID!
    description: String
    cost: Float
    expiresAt: String!
    isHot: Boolean
}
```

### Queries

```graphql
type Query {
    account(id: UUID!): AccountResponse
    accounts(filter: AccountFilter!): AccountsResponse
    client(id: UUID!): ClientResponse
}
```

### Mutations

```graphql
type Mutation {
    createClient(name: String!): ClientResponse
    updateClient(id: UUID!, name: String!): ClientResponse
    deleteClient(id: UUID!): Boolean

    createAccount(clientId: UUID!): AccountResponse
    updateAccount(id: UUID!, balance: Float): AccountResponse
    deleteAccount(id: UUID!): Boolean
}
```

### Filtering

Accounts support numeric field filtering with flexible operators:

```graphql
input AccountFilter {
    balance: NumericFilterField
}

input NumericFilterField {
    operator: NumericFieldFilterOperator!   # eq | gt | lt | gte | lte
    value: Float!
}
```

---

## 🐳 Running Locally

The project uses **Docker Compose** to spin up PostgreSQL automatically when the app starts in development mode.

```bash
docker compose up -d
./gradlew bootRun
```

