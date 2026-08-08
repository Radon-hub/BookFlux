package org.radon.reactivebookshop.user.domain.signup.steps;

import org.radon.reactivebookshop.common.JWTUtil;
import org.radon.reactivebookshop.common.orchestrator.Step;
import org.radon.reactivebookshop.user.domain.signup.SignUpContext;
import org.radon.reactivebookshop.user.presentation.dto.LoginResponse;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
@Order(3)
public class SignUpGenerateResponseStep implements Step<SignUpContext> {

    private final JWTUtil jwtUtil;

    public SignUpGenerateResponseStep(JWTUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @Override
    public Mono<SignUpContext> execute(SignUpContext context) {
        return context.getUserDetails().map(user -> {

            String accessToken = jwtUtil.generateAccessToken(user);
            String refreshToken = jwtUtil.generateRefreshToken(user);

            context.setLoginResponse(Mono.just(new LoginResponse(accessToken, refreshToken)));

            return context;
        });
    }
}
