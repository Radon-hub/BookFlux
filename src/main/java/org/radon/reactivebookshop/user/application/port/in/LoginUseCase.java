package org.radon.reactivebookshop.user.application.port.in;

import org.radon.reactivebookshop.user.presentation.dto.LoginRequest;
import org.radon.reactivebookshop.user.presentation.dto.LoginResponse;
import org.springframework.security.core.userdetails.UserDetails;
import reactor.core.publisher.Mono;

public interface LoginUseCase {
    Mono<LoginResponse> login(LoginRequest loginRequest);
}
