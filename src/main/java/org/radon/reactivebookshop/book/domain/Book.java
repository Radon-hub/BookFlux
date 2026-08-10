package org.radon.reactivebookshop.book.domain;

import org.radon.reactivebookshop.author.domain.Author;
import org.radon.reactivebookshop.category.domain.Category;
import org.radon.reactivebookshop.common.dto.PageModel;

import java.math.BigDecimal;
import java.time.Instant;

public class Book extends PageModel {

    private final Long id;
    private final String title;
    private final String isbn;
    private final String description;
    private final BigDecimal price;
    private final Author author;
    private final Category category;
    private final Instant createdAt;
    private final Instant updatedAt;

    private Book(Builder builder) {
        this.id = builder.id;
        this.title = builder.title;
        this.isbn = builder.isbn;
        this.description = builder.description;
        this.price = builder.price;
        this.author = builder.author;
        this.category = builder.category;
        this.createdAt = builder.createdAt;
        this.updatedAt = builder.updatedAt;
        this.setTotalCount(builder.totalCount);
        this.setTotalPage(builder.totalPage);
    }
    public static class Builder {
        private Long id;
        private String title;
        private String isbn;
        private String description;
        private BigDecimal price;
        private Author author;
        private Category category;
        private Instant createdAt;
        private Instant updatedAt;
        private Long totalCount;
        private int totalPage;
        public Builder setId(Long id) {
            this.id = id;
            return this;
        }
        public Builder setTotalCount(Long count) {
            this.totalCount = count;
            return this;
        }
        public Builder setTotalPage(int page) {
            this.totalPage = page;
            return this;
        }
        public Builder setTitle(String title) {
            this.title = title;
            return this;
        }
        public Builder setIsbn(String isbn) {
            this.isbn = isbn;
            return this;
        }
        public Builder setDescription(String description) {
            this.description = description;
            return this;
        }
        public Builder setPrice(BigDecimal price) {
            this.price = price;
            return this;
        }
        public Builder setAuthor(Author author) {
            this.author = author;
            return this;
        }
        public Builder setCategory(Category category) {
            this.category = category;
            return this;
        }
        public Builder setCreatedAt(Instant createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public Builder setUpdatedAt(Instant updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }
        public Book build() {
            return new Book(this);
        }
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getDescription() {
        return description;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public Author getAuthor() {
        return author;
    }

    public Category getCategory() {
        return category;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    @Override
    public String toString() {
        return "Book{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", isbn='" + isbn + '\'' +
                ", description='" + description + '\'' +
                ", price=" + price +
                ", author=" + author +
                ", category=" + category +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                '}';
    }
}
