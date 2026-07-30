package org.radon.reactivebookshop.book.application.port.out;

import org.radon.reactivebookshop.book.domain.Book;
import org.radon.reactivebookshop.book.presentation.dto.BookResponse;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;


public interface BookRepository {
    Mono<BookResponse> createBook(Book book);
    Flux<Book> getBooks();
}
