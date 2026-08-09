package org.radon.reactivebookshop.user.application.service;

import org.radon.reactivebookshop.user.application.port.in.LoginUseCase;
import org.radon.reactivebookshop.user.application.port.in.SignUpUseCase;
import org.radon.reactivebookshop.user.domain.login.LoginContext;
import org.radon.reactivebookshop.user.domain.login.LoginOrchestration;
import org.radon.reactivebookshop.user.domain.signup.SignUpContext;
import org.radon.reactivebookshop.user.domain.signup.SignUpOrchestration;
import org.radon.reactivebookshop.user.presentation.dto.LoginRequest;
import org.radon.reactivebookshop.user.presentation.dto.LoginResponse;
import org.radon.reactivebookshop.user.presentation.dto.SignUpRequest;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class AuthenticationService implements LoginUseCase, SignUpUseCase {

    private final LoginOrchestration loginOrchestration;
    private final SignUpOrchestration signUpOrchestration;

    public AuthenticationService(LoginOrchestration loginOrchestration, SignUpOrchestration signUpOrchestration) {
        this.loginOrchestration = loginOrchestration;
        this.signUpOrchestration = signUpOrchestration;
    }

    @Override
    public Mono<LoginResponse> login(LoginRequest loginRequest) {

        return loginOrchestration.execute(
                new LoginContext(
                        Mono.just(loginRequest)
                )
        ).flatMap(LoginContext::getLoginResponse);

    }

    @Override
    public Mono<LoginResponse> singUp(SignUpRequest signUpRequest) {
        return signUpOrchestration.execute(
                new SignUpContext(
                        Mono.just(signUpRequest)
                )
        ).flatMap(SignUpContext::getLoginResponse);
    }
}
