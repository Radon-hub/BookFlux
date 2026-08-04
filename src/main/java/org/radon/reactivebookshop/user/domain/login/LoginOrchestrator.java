package org.radon.reactivebookshop.user.domain.login;

import org.radon.reactivebookshop.common.orchestrator.AbstractOrchestrator;
import org.radon.reactivebookshop.common.orchestrator.Step;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class LoginOrchestrator extends AbstractOrchestrator<LoginContext> {
    protected LoginOrchestrator(List<Step<LoginContext>> steps) {
        super(steps);
    }
}
