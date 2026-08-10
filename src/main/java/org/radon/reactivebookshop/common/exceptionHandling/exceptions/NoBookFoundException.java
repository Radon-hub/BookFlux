package org.radon.reactivebookshop.common.exceptionHandling.exceptions;

import org.radon.reactivebookshop.common.exceptionHandling.ExceptionModel;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class NoBookFoundException extends ExceptionModel {
    public NoBookFoundException() {
        super("No book found in the Database.", HttpStatus.NOT_FOUND);
    }
}
