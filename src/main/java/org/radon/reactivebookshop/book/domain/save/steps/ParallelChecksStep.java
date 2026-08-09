package org.radon.reactivebookshop.book.domain.save.steps;

import org.radon.reactivebookshop.author.infrastructure.entity.AuthorEntity;
import org.radon.reactivebookshop.author.infrastructure.repository.AuthorCrudRepository;
import org.radon.reactivebookshop.book.domain.save.SaveBookContext;
import org.radon.reactivebookshop.book.infrastructure.repository.BookCrudRepository;
import org.radon.reactivebookshop.book.presentation.dto.BookResponse;
import org.radon.reactivebookshop.category.infrastructure.entity.CategoryEntity;
import org.radon.reactivebookshop.category.infrastructure.repository.CategoryCrudRepository;
import org.radon.reactivebookshop.common.dto.Mappers;
import org.radon.reactivebookshop.common.exceptionHandling.exceptions.AuthorNotFoundException;
import org.radon.reactivebookshop.common.exceptionHandling.exceptions.BookISBNExists;
import org.radon.reactivebookshop.common.exceptionHandling.exceptions.CategoryNotFoundException;
import org.radon.reactivebookshop.common.orchestrator.Step;
import org.radon.reactivebookshop.inventory.infrastructure.entity.InventoryEntity;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
@Order(1)
public class ParallelChecksStep implements Step<SaveBookContext> {

    private final BookCrudRepository bookCrudRepository;
    private final AuthorCrudRepository authorCrudRepository;
    private final CategoryCrudRepository categoryCrudRepository;

    public ParallelChecksStep(BookCrudRepository bookCrudRepository, AuthorCrudRepository authorCrudRepository, CategoryCrudRepository categoryCrudRepository) {
        this.bookCrudRepository = bookCrudRepository;
        this.authorCrudRepository = authorCrudRepository;
        this.categoryCrudRepository = categoryCrudRepository;
    }

    @Override
    public Mono<SaveBookContext> execute(SaveBookContext context) {

        return context.getBook().flatMap(book -> {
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

                        context.setAuthor(Mono.just(Mappers.toAuthor(authorEntity)));
                        context.setCategory(Mono.just(Mappers.toCategory(categoryEntity)));
                        context.setIsbn(Mono.just(tuple.getT3()));

                        return Mono.just(context);
                    });

        });


    }
}
