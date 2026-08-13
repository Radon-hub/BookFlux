package org.radon.reactivebookshop.book.application.port.out;

import org.radon.reactivebookshop.book.domain.Book;
import org.radon.reactivebookshop.book.presentation.dto.BookResponse;
import org.radon.reactivebookshop.common.dto.PageResponse;
import org.springframework.data.domain.Pageable;
import reactor.core.publisher.Mono;


public interface BookRepository {
    Mono<BookResponse> createBook(Book book);
    Mono<PageResponse<BookResponse>> getBooks(Pageable pageable);
}
