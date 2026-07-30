package org.radon.reactivebookshop.common.exceptionHandling;

import jakarta.annotation.Nullable;
import org.radon.reactivebookshop.common.dto.ErrorResponse;
import org.radon.reactivebookshop.common.dto.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ExceptionModel.class)
    public ResponseEntity<Response<Void>> handleException(
            ExceptionModel model,
            ServerHttpRequest request
    ) {
        return model.makeResponse(request.getPath().value());
    }

}
