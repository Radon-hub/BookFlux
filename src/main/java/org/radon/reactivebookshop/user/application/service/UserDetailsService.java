package org.radon.reactivebookshop.user.application.service;

import org.radon.reactivebookshop.user.domain.User;
import org.radon.reactivebookshop.user.infrastructure.repository.UserCrudRepository;
import org.springframework.security.core.userdetails.ReactiveUserDetailsService;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class UserDetailsService implements ReactiveUserDetailsService {

    private final UserCrudRepository userCrudRepository;

    public UserDetailsService(UserCrudRepository userCrudRepository) {
        this.userCrudRepository = userCrudRepository;
    }

    @Override
    public Mono<UserDetails> findByUsername(String username) {
        return userCrudRepository.findByEmail(username)
                .map( it ->
                    new User.Builder()
                            .setId(it.getId())
                            .setFirstName(it.getFirstName())
                            .setLastName(it.getLastName())
                            .setEmail(it.getEmail())
                            .setPasswordHash(it.getPasswordHash())
                            .setEnabled(it.getEnabled())
                            .setCreatedAt(it.getCreatedAt())
                            .setUpdatedAt(it.getUpdatedAt())
                            .setRole(it.getRole())
                            .build()
                );
    }

}
