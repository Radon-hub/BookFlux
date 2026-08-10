package org.radon.reactivebookshop.common.exceptionHandling.exceptions;

import org.radon.reactivebookshop.common.exceptionHandling.ExceptionModel;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class PasswordsLengthException extends ExceptionModel {
    public PasswordsLengthException() {
        super("Password is too short ... at least it should be 6 characters!", HttpStatus.BAD_REQUEST);
    }
}
