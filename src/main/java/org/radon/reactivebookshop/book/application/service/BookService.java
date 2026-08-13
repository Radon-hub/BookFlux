package org.radon.reactivebookshop.book.application.service;

import org.radon.reactivebookshop.book.application.port.in.GetBooks;
import org.radon.reactivebookshop.book.application.port.in.InsertBookUseCase;
import org.radon.reactivebookshop.book.application.port.out.BookRepository;
import org.radon.reactivebookshop.book.presentation.dto.BookResponse;
import org.radon.reactivebookshop.book.presentation.dto.InsertBookRequest;
import org.radon.reactivebookshop.common.dto.Mappers;
import org.radon.reactivebookshop.common.dto.PageResponse;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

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
    public Mono<PageResponse<BookResponse>> getBooks(Pageable pageable) {
        return bookRepository.getBooks(pageable);
    }

}
