package org.radon.reactivebookshop.common.exceptionHandling.exceptions;

import org.radon.reactivebookshop.common.exceptionHandling.ExceptionModel;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class WrongPasswordException extends ExceptionModel {
    public WrongPasswordException() {
        super("Password is incorrect!", HttpStatus.NOT_FOUND);
    }
}
