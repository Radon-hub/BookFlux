package org.radon.reactivebookshop.book.infrastructure.repository;

import org.radon.reactivebookshop.book.infrastructure.entity.BookEntity;
import org.radon.reactivebookshop.book.presentation.dto.BookResponse;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;


public interface BookCrudRepository extends ReactiveCrudRepository<BookEntity,Long> {
    Mono<BookEntity> findByIsbn(String isbn);
    Flux<BookEntity> findByTitle(String title);
    Flux<BookEntity> findByAuthorId(Long authorId);
    Flux<BookEntity> findByCategoryId(Long categoryId);
    Flux<BookEntity> findByPriceBetween(BigDecimal priceAfter, BigDecimal priceBefore);

    @Query("SELECT * FROM books LIMIT :limit OFFSET :offset")
    Flux<BookEntity> findAll(int limit,int offset);

    @Query("SELECT COUNT(*) from books")
    Mono<Long> count();

    @Query("SELECT b.id, b.title, b.isbn, b.price, a.name AS author, c.name AS category " +
            "FROM books b " +
            "JOIN authors a ON b.author_id = a.id " +
            "JOIN categories c ON b.category_id = c.id " +
            "ORDER BY b.title " +
            "LIMIT :size OFFSET :offset")
    Flux<BookResponse> findBooksByPage(int size, int offset);
}
