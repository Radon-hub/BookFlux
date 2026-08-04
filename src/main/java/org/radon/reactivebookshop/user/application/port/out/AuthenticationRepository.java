package org.radon.reactivebookshop.user.application.port.out;

import org.radon.reactivebookshop.user.presentation.dto.LoginRequest;
import org.radon.reactivebookshop.user.presentation.dto.LoginResponse;
import org.radon.reactivebookshop.user.presentation.dto.SignUpRequest;
import org.springframework.security.core.userdetails.UserDetails;
import reactor.core.publisher.Mono;

public interface AuthenticationRepository {
    Mono<UserDetails> login(LoginRequest loginRequest);
    Mono<UserDetails> singUp(SignUpRequest signUpRequest);
}
