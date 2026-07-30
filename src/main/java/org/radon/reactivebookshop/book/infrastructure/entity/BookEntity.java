package org.radon.reactivebookshop.book.infrastructure.entity;

import lombok.Getter;
import lombok.Setter;
import org.radon.reactivebookshop.common.BaseEntity;
import org.springframework.data.relational.core.mapping.Table;

import java.math.BigDecimal;

@Table("books")
@Getter
@Setter
public class BookEntity extends BaseEntity {
    private String title;

    private String isbn;

    private String description;

    private BigDecimal price;

    private Long authorId;

    private Long categoryId;

    public BookEntity() {}

    public BookEntity(String title, String isbn, String description, BigDecimal price, Long authorId, Long categoryId) {
        this.title = title;
        this.isbn = isbn;
        this.description = description;
        this.price = price;
        this.authorId = authorId;
        this.categoryId = categoryId;
    }

}
