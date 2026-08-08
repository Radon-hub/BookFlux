package org.radon.reactivebookshop.user.application.service;

import org.radon.reactivebookshop.user.application.port.in.LoginUseCase;
import org.radon.reactivebookshop.user.application.port.in.SignUpUseCase;
import org.radon.reactivebookshop.user.domain.login.LoginContext;
import org.radon.reactivebookshop.user.domain.login.LoginOrchestrator;
import org.radon.reactivebookshop.user.domain.signup.SignUpContext;
import org.radon.reactivebookshop.user.domain.signup.SignUpOrchestrator;
import org.radon.reactivebookshop.user.presentation.dto.LoginRequest;
import org.radon.reactivebookshop.user.presentation.dto.LoginResponse;
import org.radon.reactivebookshop.user.presentation.dto.SignUpRequest;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class AuthenticationService implements LoginUseCase, SignUpUseCase {

    private final LoginOrchestrator loginOrchestrator;
    private final SignUpOrchestrator signUpOrchestrator;

    public AuthenticationService(LoginOrchestrator loginOrchestrator, SignUpOrchestrator signUpOrchestrator) {
        this.loginOrchestrator = loginOrchestrator;
        this.signUpOrchestrator = signUpOrchestrator;
    }

    @Override
    public Mono<LoginResponse> login(LoginRequest loginRequest) {

        return loginOrchestrator.execute(
                new LoginContext(
                        Mono.just(loginRequest)
                )
        ).flatMap(LoginContext::getLoginResponse);

    }

    @Override
    public Mono<LoginResponse> singUp(SignUpRequest signUpRequest) {
        return signUpOrchestrator.execute(
                new SignUpContext(
                        Mono.just(signUpRequest)
                )
        ).flatMap(SignUpContext::getLoginResponse);
    }
}
