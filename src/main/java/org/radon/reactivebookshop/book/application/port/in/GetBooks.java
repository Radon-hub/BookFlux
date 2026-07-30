package org.radon.reactivebookshop.book.application.port.in;

import org.radon.reactivebookshop.book.domain.Book;
import reactor.core.publisher.Flux;

public interface GetBooks {
    Flux<Book> getBooks();
}
