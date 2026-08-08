package org.radon.reactivebookshop.user.domain.signup.steps;

import org.radon.reactivebookshop.common.exceptionHandling.exceptions.*;
import org.radon.reactivebookshop.common.orchestrator.Step;
import org.radon.reactivebookshop.user.domain.signup.SignUpContext;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

import java.util.Objects;

@Component
@Order(1)
public class SignUpValidateRequestStep implements Step<SignUpContext> {

    @Override
    public Mono<SignUpContext> execute(SignUpContext context) {
        return context.getRequest()
                .flatMap(request -> {

                    if (!request.email().contains("@")) {
                        return Mono.error(new WrongEmailException());
                    }

                    if (request.password().length() < 6) {
                        return Mono.error(new PasswordsLengthException());
                    }

                    if (!Objects.equals(
                            request.passwordConfirmation(),
                            request.password())) {

                        return Mono.error(new PasswordsMismatchException());
                    }

                    if (request.firstName().length() < 3 ||
                            request.lastName().length() < 3) {

                        return Mono.error(new FirstAndLastNameSizeException());
                    }

                    return Mono.just(context);
                });
    }
}
