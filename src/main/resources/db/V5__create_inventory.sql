CREATE TABLE inventoryEntity(
    id BIGSERIAL PRIMARY KEY,
    book_id BIGINT NOT NULL,
    quantity INTEGER NOT NULL,
    reserved_quantity INTEGER NOT NULL DEFAULT 0,
    version BIGINT NOT NULL,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL,

    CONSTRAINT fk_inventory_books
                      FOREIGN KEY (book_id)
                      REFERENCES books(id)
);