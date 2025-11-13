CREATE TABLE IF NOT EXISTS users
(
    id         BIGSERIAL,
    username   VARCHAR(50)  NOT NULL,
    email      VARCHAR(255),
    password   VARCHAR(255) NOT NULL,
    created_at TIMESTAMP WITH TIME ZONE,

    PRIMARY KEY (id),
    UNIQUE (username),
    UNIQUE (email)
);

CREATE TABLE IF NOT EXISTS codes
(
    id      BIGSERIAL,
    user_id INTEGER REFERENCES users (id) ON DELETE CASCADE,
    code    INTEGER,

    PRIMARY KEY (id)
);

CREATE TABLE IF NOT EXISTS images
(
    id           BIGSERIAL,
    bytes        oid,
    content_type VARCHAR(255),
    size         BIGINT,
    user_id      INTEGER REFERENCES users (id) ON DELETE CASCADE,

    PRIMARY KEY (id)
);

CREATE TABLE IF NOT EXISTS categories
(
    id   BIGSERIAL,
    name VARCHAR(255) NOT NULL,
    type VARCHAR(7)   NOT NULL,

    primary key (id),
    UNIQUE (name)
);

CREATE TABLE IF NOT EXISTS roles
(
    id   SERIAL,
    name VARCHAR(255) NOT NULL,

    PRIMARY KEY (id),
    UNIQUE (name)
);

CREATE TABLE IF NOT EXISTS users_roles
(
    user_id INTEGER NOT NULL REFERENCES users (id) ON DELETE CASCADE,
    role_id INTEGER NOT NULL REFERENCES roles (id) ON DELETE CASCADE,

    CONSTRAINT unique_user_role_pair UNIQUE (user_id, role_id)
);


CREATE TABLE IF NOT EXISTS wallets
(
    id                 BIGSERIAL,
    user_id            BIGINT                   NOT NULL REFERENCES users (id) ON DELETE CASCADE,
    balance            BIGINT DEFAULT 0,
    expenses           BIGINT DEFAULT 0,
    name               VARCHAR(255)             NOT NULL,
    count_of_operation BIGINT DEFAULT 0,
    created_at         TIMESTAMP WITH TIME ZONE NOT NULL,
    updated_at         TIMESTAMP WITH TIME ZONE NOT NULL,


    PRIMARY KEY (id),
    CONSTRAINT unique_user_wallet_name_pair UNIQUE (user_id, name)
);

CREATE TABLE IF NOT EXISTS operations
(
    id          BIGSERIAL,
    amount      BIGINT                   NOT NULL,
    is_income   BOOLEAN                  NOT NULL,
    wallet_id   BIGINT                   NOT NULL REFERENCES wallets (id) ON DELETE CASCADE,
    category_id INTEGER                  NOT NULL REFERENCES categories (id),
    description TEXT,
    created_at  TIMESTAMP WITH TIME ZONE NOT NULL,

    PRIMARY KEY (id)
);

CREATE TABLE IF NOT EXISTS scheduled_payments
(
    id                   BIGSERIAL,
    user_id              BIGINT                   NOT NULL REFERENCES users (id) ON DELETE CASCADE,
    wallet_id            BIGINT                   NOT NULL REFERENCES wallets (id) ON DELETE CASCADE,
    category_id          INTEGER                  NOT NULL REFERENCES categories (id),
    day_of_first_payment SMALLINT                 NOT NULL,
    period               SMALLINT,
    is_payed             BOOLEAN DEFAULT FALSE,
    created_at           TIMESTAMP WITH TIME ZONE NOT NULL,

    PRIMARY KEY (id)
);




CREATE TABLE IF NOT EXISTS front_logs
(
    id                   BIGSERIAL,
    date                 TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    description          TEXT,

    PRIMARY KEY(id)
);


