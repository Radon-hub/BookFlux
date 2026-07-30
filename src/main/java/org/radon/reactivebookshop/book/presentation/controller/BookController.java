package org.radon.reactivebookshop.book.presentation.controller;

import lombok.val;
import org.radon.reactivebookshop.book.application.port.in.GetBooks;
import org.radon.reactivebookshop.book.application.port.in.InsertBookUseCase;
import org.radon.reactivebookshop.book.application.service.BookService;
import org.radon.reactivebookshop.book.domain.Book;
import org.radon.reactivebookshop.book.presentation.dto.BookResponse;
import org.radon.reactivebookshop.book.presentation.dto.InsertBookRequest;
import org.radon.reactivebookshop.common.dto.Response;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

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
    public Mono<ResponseEntity<Response<List<Book>>>> getBooks(){
        return getBooks.getBooks()
                        .collectList()
                        .map(books ->
                                ResponseEntity.ok(new Response<>(books, null))
                        );
    }

}
