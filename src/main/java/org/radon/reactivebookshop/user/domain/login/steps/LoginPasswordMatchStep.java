package org.radon.reactivebookshop.user.domain.login.steps;

import org.radon.reactivebookshop.common.exceptionHandling.exceptions.WrongPasswordException;
import org.radon.reactivebookshop.common.orchestrator.Step;
import org.radon.reactivebookshop.user.domain.login.LoginContext;
import org.radon.reactivebookshop.user.presentation.dto.LoginRequest;
import org.springframework.core.annotation.Order;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
@Order(3)
public class LoginPasswordMatchStep implements Step<LoginContext> {

    private final PasswordEncoder passwordEncoder;

    public LoginPasswordMatchStep(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public Mono<LoginContext> execute(LoginContext context) {
        return Mono.zip(context.getRequest(),context.getUserDetails())
                .flatMap(tuple2 -> {

                        LoginRequest req = tuple2.getT1();
                        UserDetails user = tuple2.getT2();

                        boolean matched = passwordEncoder.matches(req.password(), user.getPassword());

                        if(!matched){
                            return Mono.error(new WrongPasswordException());
                        }


                        return Mono.just(context);
                    }
                );
    }
}
