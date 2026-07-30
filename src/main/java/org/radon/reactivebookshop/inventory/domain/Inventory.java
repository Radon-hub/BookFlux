package org.radon.reactivebookshop.inventory.domain;

public class Inventory {

    private final Long id;
    private final Long bookId;
    private final Integer quantity;
    private final Integer reservedQuantity;

    private Inventory(Builder builder) {
        this.id = builder.id;
        this.bookId = builder.bookId;
        this.quantity = builder.quantity;
        this.reservedQuantity = builder.reservedQuantity;
    }

    public static class Builder {

        private Long id;

        private Long bookId;

        private Integer quantity;

        private Integer reservedQuantity;

        public Builder setId(Long id) {
            this.id = id;
            return this;
        }
        public Builder setBookId(Long bookId) {
            this.bookId = bookId;
            return this;
        }
        public Builder setQuantity(Integer quantity) {
            this.quantity = quantity;
            return this;
        }
        public Builder setReservedQuantity(Integer reservedQuantity) {
            this.reservedQuantity = reservedQuantity;
            return this;
        }
        public Inventory build() {
            return new Inventory(this);
        }
    }

    public Long getId() {
        return id;
    }

    public Long getBookId() {
        return bookId;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public Integer getReservedQuantity() {
        return reservedQuantity;
    }

    @Override
    public String toString() {
        return "Inventory{" +
                "id=" + id +
                ", bookId=" + bookId +
                ", quantity=" + quantity +
                ", reservedQuantity=" + reservedQuantity +
                '}';
    }
}
