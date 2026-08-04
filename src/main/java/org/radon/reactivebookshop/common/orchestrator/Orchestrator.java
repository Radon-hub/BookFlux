package org.radon.reactivebookshop.common.orchestrator;

import reactor.core.publisher.Mono;

public interface Orchestrator<T extends Context> {
    Mono<T> execute(T context);
}
