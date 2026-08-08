package org.radon.reactivebookshop.user.domain.login.steps;

import org.radon.reactivebookshop.common.exceptionHandling.exceptions.*;
import org.radon.reactivebookshop.common.orchestrator.Step;
import org.radon.reactivebookshop.user.domain.login.LoginContext;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

import java.util.Objects;

@Component
@Order(1)
public class LoginValidateRequestStep implements Step<LoginContext> {

    @Override
    public Mono<LoginContext> execute(LoginContext context) {


        return context.getRequest()

                .flatMap(request -> {

                    if (!request.email().contains("@")) {
                        return Mono.error(new WrongEmailException());
                    }

                    if (request.password().length() < 6) {
                        return Mono.error(new PasswordsLengthException());
                    }

                    return Mono.just(context);
                });

    }

}
