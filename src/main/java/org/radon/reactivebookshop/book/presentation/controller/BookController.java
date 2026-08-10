package org.radon.reactivebookshop.book.presentation.controller;

import org.radon.reactivebookshop.book.application.port.in.GetBooks;
import org.radon.reactivebookshop.book.application.port.in.InsertBookUseCase;
import org.radon.reactivebookshop.book.domain.Book;
import org.radon.reactivebookshop.book.presentation.dto.BookResponse;
import org.radon.reactivebookshop.book.presentation.dto.InsertBookRequest;
import org.radon.reactivebookshop.common.dto.PageResponse;
import org.radon.reactivebookshop.common.dto.Response;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.util.List;

@RestController
@RequestMapping("book")
public class BookController {

    private final InsertBookUseCase insertBookUseCase;
    private final GetBooks getBooks;

    public BookController(InsertBookUseCase insertBookUseCase, GetBooks getBooks) {
        this.insertBookUseCase = insertBookUseCase;
        this.getBooks = getBooks;
    }


    @PostMapping
    public Mono<ResponseEntity<Response<BookResponse>>> saveBook(
            @RequestBody InsertBookRequest request) {

        return insertBookUseCase
                .createBook(request)
                .map(book -> ResponseEntity.ok(new Response<>(book, null)));
    }

    @GetMapping
    public Mono<ResponseEntity<PageResponse<Book>>> getBooks(
            @RequestParam(value = "page",defaultValue = "0") int page,
            @RequestParam(value = "size",defaultValue = "0") int size
    ){
        return getBooks.getBooks(PageRequest.of(page,size))
                        .collectList()
                        .map(books ->
                                ResponseEntity.ok(new PageResponse<>(
                                        books,
                                        page,
                                        size,
                                        books.getFirst().getTotalCount(),
                                        books.getFirst().getTotalPage()
                                ))
                        );
    }

}
