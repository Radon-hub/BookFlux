package org.radon.reactivebookshop.common.exceptionHandling.exceptions;

import org.radon.reactivebookshop.common.exceptionHandling.ExceptionModel;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class TokenNotValidException extends ExceptionModel {
    public TokenNotValidException() {
        super("Token is not valid!", HttpStatus.BAD_REQUEST);
    }
}
