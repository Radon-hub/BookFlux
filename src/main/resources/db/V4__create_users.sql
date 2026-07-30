DROP TABLE IF EXISTS public.users;
CREATE TABLE users
(
    id VARCHAR(150) PRIMARY KEY,

    first_name VARCHAR(100),

    last_name VARCHAR(100),

    email VARCHAR(255) UNIQUE NOT NULL,

    role role NOT NULL,

    password_hash TEXT NOT NULL,

    enabled BOOLEAN NOT NULL,

    created_at TIMESTAMP NOT NULL,

    updated_at TIMESTAMP NOT NULL
);


CREATE TYPE role as ENUM(
    'USER',
    'ADMIN'
);