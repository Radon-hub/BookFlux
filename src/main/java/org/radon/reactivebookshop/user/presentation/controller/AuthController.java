package org.radon.reactivebookshop.user.presentation.controller;

import org.radon.reactivebookshop.common.dto.Response;
import org.radon.reactivebookshop.user.application.port.in.LoginUseCase;
import org.radon.reactivebookshop.user.application.port.in.SignUpUseCase;
import org.radon.reactivebookshop.user.presentation.dto.LoginRequest;
import org.radon.reactivebookshop.user.presentation.dto.LoginResponse;
import org.radon.reactivebookshop.user.presentation.dto.SignUpRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("auth")
public class AuthController {

    private final LoginUseCase loginUseCase;
    private final SignUpUseCase signUpUseCase;

    public AuthController(LoginUseCase loginUseCase, SignUpUseCase signUpUseCase) {
        this.loginUseCase = loginUseCase;
        this.signUpUseCase = signUpUseCase;
    }

    @PostMapping("login")
    public Mono<ResponseEntity<Response<LoginResponse>>> login(@RequestBody LoginRequest loginRequest){
        return loginUseCase.login(loginRequest).map(loginResponse -> ResponseEntity.ok(new Response<>(loginResponse,null)));
    }

    @PostMapping("sing-up")
    public Mono<ResponseEntity<Response<LoginResponse>>> singUp(@RequestBody SignUpRequest signUpRequest){
        return signUpUseCase.singUp(signUpRequest).map(loginResponse -> ResponseEntity.ok(new Response<>(loginResponse,null)));
    }

}
