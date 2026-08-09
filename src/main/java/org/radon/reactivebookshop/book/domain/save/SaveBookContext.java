package org.radon.reactivebookshop.book.domain.save;

import org.radon.reactivebookshop.author.domain.Author;
import org.radon.reactivebookshop.book.domain.Book;
import org.radon.reactivebookshop.book.presentation.dto.BookResponse;
import org.radon.reactivebookshop.category.domain.Category;
import org.radon.reactivebookshop.common.orchestrator.Context;
import org.radon.reactivebookshop.inventory.domain.Inventory;
import reactor.core.publisher.Mono;

public class SaveBookContext implements Context {

    private final Mono<Book> book;

    private Mono<BookResponse> response;

    private Mono<Author> author;
    private Mono<Category> category;
    private Mono<Boolean> isbn;
    private Mono<Inventory> inventory;

    public SaveBookContext(Book book) {
        this.book = Mono.just(book);
    }

    public Mono<Book> getBook() {
        return book;
    }

    public Mono<BookResponse> getResponse() {
        return response;
    }

    public void setResponse(Mono<BookResponse> response) {
        this.response = response;
    }

    public Mono<Author> getAuthor() {
        return author;
    }

    public void setAuthor(Mono<Author> author) {
        this.author = author;
    }

    public Mono<Category> getCategory() {
        return category;
    }

    public void setCategory(Mono<Category> category) {
        this.category = category;
    }

    public Mono<Boolean> getIsbn() {
        return isbn;
    }

    public void setIsbn(Mono<Boolean> isbn) {
        this.isbn = isbn;
    }

    public Mono<Inventory> getInventory() {
        return inventory;
    }

    public void setInventory(Mono<Inventory> inventory) {
        this.inventory = inventory;
    }
}
