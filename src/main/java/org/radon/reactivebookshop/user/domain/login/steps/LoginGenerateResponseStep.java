package org.radon.reactivebookshop.user.domain.login.steps;

import org.radon.reactivebookshop.common.JWTUtil;
import org.radon.reactivebookshop.common.orchestrator.Step;
import org.radon.reactivebookshop.user.domain.login.LoginContext;
import org.radon.reactivebookshop.user.presentation.dto.LoginResponse;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
@Order(4)
public class LoginGenerateResponseStep implements Step<LoginContext> {

    private final JWTUtil jwtUtil;

    public LoginGenerateResponseStep(JWTUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @Override
    public Mono<LoginContext> execute(LoginContext context) {
        return context.getUserDetails().map(user -> {

            String accessToken = jwtUtil.generateAccessToken(user);
            String refreshToken = jwtUtil.generateRefreshToken(user);

            context.setLoginResponse(Mono.just(new LoginResponse(accessToken, refreshToken)));

            return context;
        });

    }
}
