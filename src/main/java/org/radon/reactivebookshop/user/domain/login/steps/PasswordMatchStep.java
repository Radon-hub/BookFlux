package org.radon.reactivebookshop.user.domain.login.steps;

import org.radon.reactivebookshop.common.orchestrator.Step;
import org.radon.reactivebookshop.user.domain.login.LoginContext;
import org.radon.reactivebookshop.user.presentation.dto.LoginRequest;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
public class PasswordMatchStep implements Step<LoginContext> {

    private final PasswordEncoder passwordEncoder;

    public PasswordMatchStep(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public Mono<LoginContext> execute(LoginContext context) {
        return Mono.zip(context.getRequest(),context.getUserDetails())
                .map(tuple2 -> {

                        LoginRequest req = tuple2.getT1();
                        UserDetails user = tuple2.getT2();

                        context.setPasswordsMatch(passwordEncoder.matches(req.password(), user.getPassword()));

                        return context;
                    }
                );
    }
}
