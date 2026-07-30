package org.radon.reactivebookshop.book.application.port.in;

import org.radon.reactivebookshop.book.presentation.dto.BookResponse;
import org.radon.reactivebookshop.book.presentation.dto.InsertBookRequest;
import reactor.core.publisher.Mono;

public interface InsertBookUseCase {
    Mono<BookResponse> createBook(InsertBookRequest request);
}
