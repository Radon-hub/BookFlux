package org.radon.reactivebookshop.common.exceptionHandling.exceptions;

import org.radon.reactivebookshop.common.exceptionHandling.ExceptionModel;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class PasswordsMismatchException extends ExceptionModel {
    public PasswordsMismatchException() {
        super("Password and confirmation are not same!", HttpStatus.BAD_REQUEST);
    }
}
