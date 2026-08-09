package org.radon.reactivebookshop.user.domain.login;

import org.radon.reactivebookshop.common.orchestrator.AbstractOrchestrator;
import org.radon.reactivebookshop.common.orchestrator.Step;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class LoginOrchestration extends AbstractOrchestrator<LoginContext> {
    protected LoginOrchestration(List<Step<LoginContext>> steps) {
        super(steps);
    }
}
