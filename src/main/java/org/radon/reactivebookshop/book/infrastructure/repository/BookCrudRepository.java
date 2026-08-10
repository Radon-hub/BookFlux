package org.radon.reactivebookshop.book.infrastructure.repository;

import org.radon.reactivebookshop.book.infrastructure.entity.BookEntity;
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
}
