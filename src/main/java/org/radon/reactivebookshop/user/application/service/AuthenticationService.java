package org.radon.reactivebookshop.user.application.service;

import org.radon.reactivebookshop.common.JWTUtil;
import org.radon.reactivebookshop.common.exceptionHandling.exceptions.UserNotFoundException;
import org.radon.reactivebookshop.common.exceptionHandling.exceptions.WrongPasswordException;
import org.radon.reactivebookshop.user.application.port.in.LoginUseCase;
import org.radon.reactivebookshop.user.application.port.in.SignUpUseCase;
import org.radon.reactivebookshop.user.application.port.out.AuthenticationRepository;
import org.radon.reactivebookshop.user.presentation.dto.LoginRequest;
import org.radon.reactivebookshop.user.presentation.dto.LoginResponse;
import org.radon.reactivebookshop.user.presentation.dto.SignUpRequest;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class AuthenticationService implements LoginUseCase, SignUpUseCase {

    private final JWTUtil jwtUtil;
    private final AuthenticationRepository authenticationRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthenticationService(AuthenticationRepository authenticationRepository, PasswordEncoder passwordEncoder, JWTUtil jwtUtil) {
        this.authenticationRepository = authenticationRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    @Override
    public Mono<LoginResponse> login(LoginRequest loginRequest) {

        return authenticationRepository.login(loginRequest)
                .switchIfEmpty(Mono.error(new UserNotFoundException()))
                .flatMap(user -> {

                    boolean matches = passwordEncoder.matches(
                            loginRequest.password(),
                            user.getPassword()
                    );

                    if (!matches) {
                        return Mono.error(new WrongPasswordException());
                    }

                    String accessToken = jwtUtil.generateAccessToken(user);
                    String refreshToken = jwtUtil.generateRefreshToken(user);

                    return Mono.just(new LoginResponse(accessToken,refreshToken));
                });

    }

    @Override
    public Mono<LoginResponse> singUp(SignUpRequest signUpRequest) {
        return authenticationRepository.singUp(signUpRequest).map(userDetails -> new LoginResponse(
                jwtUtil.generateAccessToken(userDetails),
                jwtUtil.generateRefreshToken(userDetails)
        ));
    }
}
