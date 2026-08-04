package org.radon.reactivebookshop.user.domain.login;

import org.radon.reactivebookshop.common.orchestrator.Context;
import org.radon.reactivebookshop.user.presentation.dto.LoginRequest;
import org.radon.reactivebookshop.user.presentation.dto.LoginResponse;
import org.springframework.security.core.userdetails.UserDetails;
import reactor.core.publisher.Mono;

public class LoginContext implements Context {

    private final Mono<LoginRequest> request;

    private Mono<UserDetails> userDetails;

    private Mono<LoginResponse> loginResponse;

    private Boolean isPasswordsMatch;


    public LoginContext(Mono<LoginRequest> request) {
        this.request = request;
    }

    public Mono<LoginRequest> getRequest() {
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

    public Boolean getPasswordsMatch() {
        return isPasswordsMatch;
    }

    public void setPasswordsMatch(Boolean passwordsMatch) {
        isPasswordsMatch = passwordsMatch;
    }
}
