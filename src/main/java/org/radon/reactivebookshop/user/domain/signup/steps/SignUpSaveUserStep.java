package org.radon.reactivebookshop.user.domain.signup.steps;

import org.radon.reactivebookshop.common.exceptionHandling.exceptions.UserNotFoundException;
import org.radon.reactivebookshop.common.orchestrator.Step;
import org.radon.reactivebookshop.user.application.port.out.AuthenticationRepository;
import org.radon.reactivebookshop.user.domain.signup.SignUpContext;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
@Order(2)
public class SignUpSaveUserStep implements Step<SignUpContext> {

    private final AuthenticationRepository authenticationRepository;

    public SignUpSaveUserStep(AuthenticationRepository authenticationRepository) {
        this.authenticationRepository = authenticationRepository;
    }

    @Override
    public Mono<SignUpContext> execute(SignUpContext context) {
        return  context.getRequest().flatMap(request -> authenticationRepository
                .singUp(request)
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
