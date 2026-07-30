package org.radon.reactivebookshop.inventory.infrastructure.repository;

import org.radon.reactivebookshop.inventory.infrastructure.entity.InventoryEntity;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Mono;

public interface InventoryCrudRepository extends ReactiveCrudRepository<InventoryEntity,Long> {
    Mono<InventoryEntity> findByBookId(Long bookId);
}
