package org.radon.reactivebookshop.user.infrastructure.repository;

import org.radon.reactivebookshop.user.infrastructure.entity.UserEntity;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

public interface UserCrudRepository extends ReactiveCrudRepository<UserEntity,UUID> {
    Flux<UserEntity> findByFirstName(String firstName);
    Flux<UserEntity> findByLastName(String lastName);
    Flux<UserEntity> findByEmail(String email);
    Flux<UserEntity> findByFirstNameAndLastName(String firstName, String lastName);
    Mono<UserEntity> findById(UUID id);
}
