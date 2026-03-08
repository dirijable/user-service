--liquibase formatted sql

--changeset dirijable:1
CREATE TABLE users
(
    id         BIGSERIAL PRIMARY KEY,
    name       VARCHAR(128) NOT NULL,
    surname    VARCHAR(128) NOT NULL,
    birth_date DATE         NOT NULL,
    email      VARCHAR(64)  NOT NULL UNIQUE,
    active     BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMPTZ  NOT NULL,
    updated_at TIMESTAMPTZ  NOT NULL
);
--rollback DROP TABLE users;

--changeset dirijable:2
CREATE TABLE payment_cards
(
    id              BIGSERIAL PRIMARY KEY,
    user_id         BIGINT       NOT NULL,
    number          VARCHAR(16)  NOT NULL UNIQUE,
    holder          VARCHAR(256) NOT NULL,
    expiration_date DATE         NOT NULL,
    active          BOOLEAN DEFAULT TRUE,
    created_at      TIMESTAMPTZ  NOT NULL,
    updated_at      TIMESTAMPTZ  NOT NULL,
    CONSTRAINT fk_cards_user FOREIGN KEY (user_id) REFERENCES users (id)
);
--rollback DROP TABLE payment_cards;

--changeset dirijable:3
CREATE INDEX idx_payment_cards_user_id ON payment_cards (user_id);
CREATE INDEX idx_payment_cards_number ON payment_cards (number);
--rollback DROP INDEX idx_payment_cards_user_id;
--rollback DROP INDEX idx_payment_cards_number;