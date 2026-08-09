package org.radon.reactivebookshop.book.domain.save;

import org.radon.reactivebookshop.common.orchestrator.AbstractOrchestrator;
import org.radon.reactivebookshop.common.orchestrator.Step;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class SaveBookOrchestration extends AbstractOrchestrator<SaveBookContext> {
    protected SaveBookOrchestration(List<Step<SaveBookContext>> steps) {
        super(steps);
    }
}
