package org.radon.reactivebookshop.common.exceptionHandling.exceptions;

import org.radon.reactivebookshop.common.exceptionHandling.ExceptionModel;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class BookISBNExists extends ExceptionModel {
    public BookISBNExists(String isbn) {
        super("There is an book exists with this ISBN : " + isbn, HttpStatus.CONFLICT);
    }
}
