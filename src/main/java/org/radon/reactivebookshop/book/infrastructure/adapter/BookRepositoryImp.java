package org.radon.reactivebookshop.book.infrastructure.adapter;

import org.radon.reactivebookshop.author.infrastructure.entity.AuthorEntity;
import org.radon.reactivebookshop.author.infrastructure.repository.AuthorCrudRepository;
import org.radon.reactivebookshop.book.application.port.out.BookRepository;
import org.radon.reactivebookshop.book.domain.Book;
import org.radon.reactivebookshop.book.infrastructure.repository.BookCrudRepository;
import org.radon.reactivebookshop.book.presentation.dto.BookResponse;
import org.radon.reactivebookshop.category.infrastructure.entity.CategoryEntity;
import org.radon.reactivebookshop.category.infrastructure.repository.CategoryCrudRepository;
import org.radon.reactivebookshop.common.dto.Mappers;
import org.radon.reactivebookshop.common.exceptionHandling.exceptions.AuthorNotFoundException;
import org.radon.reactivebookshop.common.exceptionHandling.exceptions.BookISBNExists;
import org.radon.reactivebookshop.common.exceptionHandling.exceptions.CategoryNotFoundException;
import org.radon.reactivebookshop.common.exceptionHandling.exceptions.NoBookFoundException;
import org.radon.reactivebookshop.inventory.infrastructure.entity.InventoryEntity;
import org.radon.reactivebookshop.inventory.infrastructure.repository.InventoryCrudRepository;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.reactive.TransactionalOperator;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;


@Repository
public class BookRepositoryImp implements BookRepository {

    private final BookCrudRepository bookCrudRepository;
    private final AuthorCrudRepository authorCrudRepository;
    private final CategoryCrudRepository categoryCrudRepository;
    private final InventoryCrudRepository inventoryCrudRepository;
    private final TransactionalOperator transactionalOperator;

    public BookRepositoryImp(BookCrudRepository bookCrudRepository, AuthorCrudRepository authorCrudRepository, CategoryCrudRepository categoryCrudRepository, InventoryCrudRepository inventoryCrudRepository, TransactionalOperator transactionalOperator) {
        this.bookCrudRepository = bookCrudRepository;
        this.authorCrudRepository = authorCrudRepository;
        this.categoryCrudRepository = categoryCrudRepository;
        this.inventoryCrudRepository = inventoryCrudRepository;
        this.transactionalOperator = transactionalOperator;
    }

    @Override
    public Mono<BookResponse> createBook(Book book) {

        Mono<AuthorEntity> authorMono = authorCrudRepository.findById(book.getAuthor().getId()).switchIfEmpty(
                Mono.error(new AuthorNotFoundException())
        );

        Mono<CategoryEntity> categoryMono = categoryCrudRepository.findById(book.getCategory().getId()).switchIfEmpty(
                Mono.error(new CategoryNotFoundException())
        );

        Mono<Boolean> isbnMono =
                bookCrudRepository.findByIsbn(book.getIsbn())
                        .flatMap(bookEntity ->
                                Mono.error(new BookISBNExists(bookEntity.getIsbn())))
                        .thenReturn(true);

        return Mono.zip(authorMono, categoryMono, isbnMono)
                .flatMap(tuple -> {

                    AuthorEntity authorEntity = tuple.getT1();
                    CategoryEntity categoryEntity = tuple.getT2();

                    return bookCrudRepository.save(Mappers.toBookEntity(book))
                            .flatMap(savedBook -> {

                                InventoryEntity inventoryEntity = new InventoryEntity();

                                inventoryEntity.setBookId(savedBook.getId());
                                inventoryEntity.setQuantity(0);

                                return inventoryCrudRepository.save(inventoryEntity)
                                        .thenReturn(savedBook);

                            })
                            .map(savedBook -> new BookResponse(
                                    savedBook.getId(),
                                    savedBook.getTitle(),
                                    savedBook.getIsbn(),
                                    savedBook.getDescription(),
                                    savedBook.getPrice(),
                                    authorEntity.getName(),
                                    categoryEntity.getName()
                            ))
                            .as(transactionalOperator::transactional);
                });
    }

    @Override
    public Flux<Book> getBooks(Pageable pageable) {

        return bookCrudRepository.findAll(pageable.getPageSize(),pageable.getPageNumber()).flatMapSequential(bookEntity -> {

            Mono<Long> bookCount = bookCrudRepository.count().switchIfEmpty(
                    Mono.error(new NoBookFoundException())
            );

            Mono<AuthorEntity> authorMono = authorCrudRepository.findById(bookEntity.getAuthorId()).switchIfEmpty(
                    Mono.error(new AuthorNotFoundException())
            );

            Mono<CategoryEntity> categoryMono = categoryCrudRepository.findById(bookEntity.getCategoryId()).switchIfEmpty(
                    Mono.error(new CategoryNotFoundException())
            );

            return Mono.zip(authorMono, categoryMono,bookCount)
                    .map(tuple -> {
                        AuthorEntity authorEntity = tuple.getT1();
                        CategoryEntity categoryEntity = tuple.getT2();
                        Long totalCount = tuple.getT3();
                        return new Book.Builder()
                                .setId(bookEntity.getId())
                                .setTitle(bookEntity.getTitle())
                                .setIsbn(bookEntity.getIsbn())
                                .setDescription(bookEntity.getDescription())
                                .setPrice(bookEntity.getPrice())
                                .setUpdatedAt(bookEntity.getUpdatedAt())
                                .setCreatedAt(bookEntity.getCreatedAt())
                                .setAuthor(Mappers.toAuthor(authorEntity))
                                .setCategory(Mappers.toCategory(categoryEntity))
                                .setTotalCount(totalCount)
                                .setTotalPage((int) Math.ceil((double) totalCount / pageable.getPageSize()))
                                .build();
                    });
        });
    }
}
