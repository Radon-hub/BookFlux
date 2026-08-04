package org.radon.reactivebookshop.user.application.port.in;

import org.radon.reactivebookshop.user.presentation.dto.LoginResponse;
import org.radon.reactivebookshop.user.presentation.dto.SignUpRequest;
import reactor.core.publisher.Mono;

public interface SignUpUseCase {
    Mono<LoginResponse> singUp(SignUpRequest signUpRequest);
}
