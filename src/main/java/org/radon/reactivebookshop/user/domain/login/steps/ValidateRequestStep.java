package org.radon.reactivebookshop.user.domain.login.steps;

import org.radon.reactivebookshop.common.exceptionHandling.exceptions.WrongEmailException;
import org.radon.reactivebookshop.common.exceptionHandling.exceptions.WrongPasswordException;
import org.radon.reactivebookshop.common.orchestrator.Step;
import org.radon.reactivebookshop.user.domain.login.LoginContext;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
public class ValidateRequestStep implements Step<LoginContext> {

    @Override
    public Mono<LoginContext> execute(LoginContext context) {

        return context.getRequest()
                .handle((request, sink) -> {

                    if (!request.email().contains("@")) {
                        sink.error(new WrongEmailException());
                        return;
                    }

                    if (request.password().length() < 6) {
                        sink.error(new WrongPasswordException());
                        return;
                    }

                    sink.next(context);
                });
    }

}
