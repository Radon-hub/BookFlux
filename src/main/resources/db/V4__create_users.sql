DROP TABLE IF EXISTS public.users;

DROP TYPE role;

CREATE EXTENSION IF NOT EXISTS "pgcrypto";


CREATE TYPE role as ENUM(
    'USER',
    'ADMIN'
    );

CREATE TABLE users
(
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),

    first_name VARCHAR(100),

    last_name VARCHAR(100),

    email VARCHAR(255) UNIQUE NOT NULL,

    role VARCHAR(20) NOT NULL,

    password_hash TEXT NOT NULL,

    enabled BOOLEAN NOT NULL,

    created_at TIMESTAMP NOT NULL,

    updated_at TIMESTAMP NOT NULL
);

