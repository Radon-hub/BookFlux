package org.radon.reactivebookshop.category.infrastructure.repository;

import org.radon.reactivebookshop.category.infrastructure.entity.CategoryEntity;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Mono;

public interface CategoryCrudRepository extends ReactiveCrudRepository<CategoryEntity,Long> {
    Mono<CategoryEntity> findByName(String name);
    Mono<CategoryEntity> findById(long id);
}
