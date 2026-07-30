package org.radon.reactivebookshop.common.dto;

import org.radon.reactivebookshop.author.domain.Author;
import org.radon.reactivebookshop.author.infrastructure.entity.AuthorEntity;
import org.radon.reactivebookshop.book.domain.Book;
import org.radon.reactivebookshop.book.infrastructure.entity.BookEntity;
import org.radon.reactivebookshop.book.presentation.dto.BookResponse;
import org.radon.reactivebookshop.book.presentation.dto.InsertBookRequest;
import org.radon.reactivebookshop.category.domain.Category;
import org.radon.reactivebookshop.category.infrastructure.entity.CategoryEntity;

public class Mappers {
    public static Category toCategory(CategoryEntity categoryEntity) {
        return new Category.Builder()
                .setId(categoryEntity.getId())
                .setName(categoryEntity.getName())
                .setDescription(categoryEntity.getDescription())
                .build();
    }
    public static Author toAuthor(AuthorEntity authorEntity) {
        return new Author.Builder()
                .setId(authorEntity.getId())
                .setName(authorEntity.getName())
                .setBiography(authorEntity.getBiography())
                .setBirthDate(authorEntity.getBirthDate())
                .build();
    }
    public static BookResponse toBookResponse(Book book) {
        return new BookResponse(
                book.getId(),
                book.getTitle(),
                book.getIsbn(),
                book.getDescription(),
                book.getPrice(),
                null,
                null
        );
    }

    public static BookEntity toBookEntity(Book book) {
        return new BookEntity(
                book.getTitle(),
                book.getIsbn(),
                book.getDescription(),
                book.getPrice(),
                book.getAuthor().getId(),
                book.getCategory().getId()
        );
    }

    public static Book toBook(InsertBookRequest request){
        return new Book.Builder()
                .setTitle(request.title())
                .setIsbn(request.isbn())
                .setDescription(request.description())
                .setPrice(request.price())
                .setAuthor(new Author.Builder().setId(request.authorId()).build())
                .setCategory(new Category.Builder().setId(request.categoryId()).build())
                .build();
    }

    public static Book toBook(BookEntity bookEntity) {
        return new Book.Builder()
                .setId(bookEntity.getId())
                .setTitle(bookEntity.getTitle())
                .setIsbn(bookEntity.getIsbn())
                .setDescription(bookEntity.getDescription())
                .setPrice(bookEntity.getPrice())
                .setAuthor(new Author.Builder().setId(bookEntity.getAuthorId()).build())
                .setCategory(new Category.Builder().setId(bookEntity.getCategoryId()).build())
                .setCreatedAt(bookEntity.getCreatedAt())
                .setUpdatedAt(bookEntity.getUpdatedAt())
                .build();
    }

}
