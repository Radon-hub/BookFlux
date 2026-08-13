package org.radon.reactivebookshop.book.application.port.in;

import org.radon.reactivebookshop.book.presentation.dto.BookResponse;
import org.radon.reactivebookshop.common.dto.PageResponse;
import org.springframework.data.domain.Pageable;
import reactor.core.publisher.Mono;

public interface GetBooks {
    Mono<PageResponse<BookResponse>> getBooks(Pageable pageable);
}
