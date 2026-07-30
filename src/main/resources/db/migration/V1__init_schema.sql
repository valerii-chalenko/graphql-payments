CREATE TABLE client
(
    id         UUID PRIMARY KEY,
    created_at TIMESTAMPTZ  NOT NULL DEFAULT now(),
    updated_at TIMESTAMPTZ  NOT NULL DEFAULT now(),
    name       VARCHAR(128) NOT NULL
);

CREATE TABLE account
(
    id         UUID PRIMARY KEY,
    created_at TIMESTAMPTZ                 NOT NULL DEFAULT now(),
    updated_at TIMESTAMPTZ                 NOT NULL DEFAULT now(),
    client_id  UUID REFERENCES client (id) NOT NULL,
    balance    NUMERIC(10, 2)              NOT NULL DEFAULT 0
);
