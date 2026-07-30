package org.radon.reactivebookshop.book.application.service;

import org.radon.reactivebookshop.book.application.port.in.GetBooks;
import org.radon.reactivebookshop.book.application.port.in.InsertBookUseCase;
import org.radon.reactivebookshop.book.application.port.out.BookRepository;
import org.radon.reactivebookshop.book.domain.Book;
import org.radon.reactivebookshop.book.presentation.dto.BookResponse;
import org.radon.reactivebookshop.book.presentation.dto.InsertBookRequest;
import org.radon.reactivebookshop.common.dto.Mappers;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Service
public class BookService implements InsertBookUseCase, GetBooks {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    public Mono<BookResponse> createBook(InsertBookRequest request) {
        return bookRepository.createBook(Mappers.toBook(request));
    }

    @Override
    public Flux<Book> getBooks() {
        return bookRepository.getBooks();
    }

    public Mono<String> getBooksContext() {
        return Mono.just("Book1").flatMap(book -> {
            return Mono.deferContextual(contextView -> {

                String trans = contextView.get("Transaction");

                System.out.println("Transaction: " + trans);

                return Mono.just(book+ " : " + trans);

            });
        });
    }
}
