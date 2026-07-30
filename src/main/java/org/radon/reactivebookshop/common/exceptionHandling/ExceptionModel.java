package org.radon.reactivebookshop.common.exceptionHandling;

import org.radon.reactivebookshop.common.dto.ErrorResponse;
import org.radon.reactivebookshop.common.dto.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

public class ExceptionModel extends RuntimeException {
    private final String message;
    private final HttpStatus httpStatus;

    public ExceptionModel(String message, HttpStatus httpStatus) {
        super(message);
        this.message = message;
        this.httpStatus = httpStatus;
    }

    public ResponseEntity<Response<Void>> makeResponse(String path){
        return ResponseEntity.status(httpStatus).body(new Response<>(null,new ErrorResponse(
                httpStatus.value(),
                httpStatus.name(),
                message,
                path
        )));
    }
}
