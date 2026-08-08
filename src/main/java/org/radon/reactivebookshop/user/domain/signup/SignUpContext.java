package org.radon.reactivebookshop.user.domain.signup;

import org.radon.reactivebookshop.common.orchestrator.Context;
import org.radon.reactivebookshop.user.presentation.dto.LoginResponse;
import org.radon.reactivebookshop.user.presentation.dto.SignUpRequest;
import org.springframework.security.core.userdetails.UserDetails;
import reactor.core.publisher.Mono;

public class SignUpContext implements Context {

    private final Mono<SignUpRequest> request;

    private Mono<UserDetails> userDetails;

    private Mono<LoginResponse> loginResponse;


    public SignUpContext(Mono<SignUpRequest> request) {
        this.request = request;
    }

    public Mono<SignUpRequest> getRequest() {
        return request;
    }

    public Mono<UserDetails> getUserDetails() {
        return userDetails;
    }

    public void setUserDetails(Mono<UserDetails> userDetails) {
        this.userDetails = userDetails;
    }

    public Mono<LoginResponse> getLoginResponse() {
        return loginResponse;
    }

    public void setLoginResponse(Mono<LoginResponse> loginResponse) {
        this.loginResponse = loginResponse;
    }
}
