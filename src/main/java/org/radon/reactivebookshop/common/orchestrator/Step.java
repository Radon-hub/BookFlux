package org.radon.reactivebookshop.common.orchestrator;

import reactor.core.publisher.Mono;

public interface Step<T extends Context> {
    Mono<T> execute(T context);
}
