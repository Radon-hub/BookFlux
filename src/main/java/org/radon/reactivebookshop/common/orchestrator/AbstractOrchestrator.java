package org.radon.reactivebookshop.common.orchestrator;

import reactor.core.publisher.Mono;

import java.util.List;

public abstract class AbstractOrchestrator<T extends Context> implements Orchestrator<T> {

    private final List<Step<T>> steps;

    protected AbstractOrchestrator(List<Step<T>> steps) {
        this.steps = steps;
    }

    @Override
    public Mono<T> execute(T context) {

        Mono<T> mono = Mono.just(context);

        for (Step<T> step : steps) {
            mono = mono.flatMap(step::execute);
        }

        return mono;
    }

}
