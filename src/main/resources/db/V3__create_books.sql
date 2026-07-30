CREATE TABLE books(
    id BIGSERIAL PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    isbn VARCHAR(50) UNIQUE NOT NULL,
    description TEXT,
    price NUMERIC(10,2) NOT NULL,
    author_id BIGINT NOT NULL,
    category_id BIGINT NOT NULL,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL,

    CONSTRAINT fk_book_author
                  FOREIGN KEY (author_id)
                  REFERENCES authors(id),
    CONSTRAINT fk_book_category
                  FOREIGN KEY (category_id)
                  REFERENCES categories(id)
);