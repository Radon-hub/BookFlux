package org.radon.reactivebookshop.common.exceptionHandling.exceptions;

import org.radon.reactivebookshop.common.exceptionHandling.ExceptionModel;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class FirstAndLastNameSizeException extends ExceptionModel {
    public FirstAndLastNameSizeException() {
        super("First name or last name size must be bigger than 2.", HttpStatus.BAD_REQUEST);
    }
}
