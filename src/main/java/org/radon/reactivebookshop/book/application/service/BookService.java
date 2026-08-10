package org.radon.reactivebookshop.book.application.service;

import org.radon.reactivebookshop.book.application.port.in.GetBooks;
import org.radon.reactivebookshop.book.application.port.in.InsertBookUseCase;
import org.radon.reactivebookshop.book.application.port.out.BookRepository;
import org.radon.reactivebookshop.book.domain.Book;
import org.radon.reactivebookshop.book.presentation.dto.BookResponse;
import org.radon.reactivebookshop.book.presentation.dto.InsertBookRequest;
import org.radon.reactivebookshop.common.dto.Mappers;
import org.springframework.data.domain.Pageable;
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
    public Flux<Book> getBooks(Pageable pageable) {
        return bookRepository.getBooks(pageable);
    }

}
