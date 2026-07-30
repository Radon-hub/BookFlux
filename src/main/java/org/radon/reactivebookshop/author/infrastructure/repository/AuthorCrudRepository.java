package org.radon.reactivebookshop.author.infrastructure.repository;

import org.radon.reactivebookshop.author.infrastructure.entity.AuthorEntity;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface AuthorCrudRepository extends ReactiveCrudRepository<AuthorEntity,Long> {
    Flux<AuthorEntity> findByName(String name);
    Mono<AuthorEntity> findById(long id);
}
