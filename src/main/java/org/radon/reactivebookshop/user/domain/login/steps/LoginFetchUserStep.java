package org.radon.reactivebookshop.user.domain.login.steps;

import org.radon.reactivebookshop.common.exceptionHandling.exceptions.UserNotFoundException;
import org.radon.reactivebookshop.common.orchestrator.Step;
import org.radon.reactivebookshop.user.application.port.out.AuthenticationRepository;
import org.radon.reactivebookshop.user.domain.login.LoginContext;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
@Order(2)
public class LoginFetchUserStep implements Step<LoginContext> {

    private final AuthenticationRepository authenticationRepository;

    public LoginFetchUserStep(AuthenticationRepository authenticationRepository) {
        this.authenticationRepository = authenticationRepository;
    }

    @Override
    public Mono<LoginContext> execute(LoginContext context) {
        return  context.getRequest().flatMap(request -> authenticationRepository
                        .login(request)
                        .switchIfEmpty(
                                Mono.error(new UserNotFoundException()))
                        .map(user -> {
                            context.setUserDetails(Mono.just(user));
                            return context;
                            }
                        )
                );

    }
}
