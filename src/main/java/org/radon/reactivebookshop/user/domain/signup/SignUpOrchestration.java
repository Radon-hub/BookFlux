package org.radon.reactivebookshop.user.domain.signup;

import org.radon.reactivebookshop.common.orchestrator.AbstractOrchestrator;
import org.radon.reactivebookshop.common.orchestrator.Step;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class SignUpOrchestration extends AbstractOrchestrator<SignUpContext> {
    protected SignUpOrchestration(List<Step<SignUpContext>> pipelines) {
        super(pipelines);
    }
}
