package org.radon.reactivebookshop.book.application.port.in;

import org.radon.reactivebookshop.book.domain.Book;
import org.springframework.data.domain.Pageable;
import reactor.core.publisher.Flux;

public interface GetBooks {
    Flux<Book> getBooks(Pageable pageable);
}
