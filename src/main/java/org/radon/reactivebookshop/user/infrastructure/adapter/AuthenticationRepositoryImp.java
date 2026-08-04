package org.radon.reactivebookshop.user.infrastructure.adapter;

import lombok.val;
import org.radon.reactivebookshop.common.exceptionHandling.exceptions.UserAlreadyExistException;
import org.radon.reactivebookshop.common.exceptionHandling.exceptions.WrongEmailException;
import org.radon.reactivebookshop.user.application.port.out.AuthenticationRepository;
import org.radon.reactivebookshop.user.application.service.UserDetailsService;
import org.radon.reactivebookshop.user.domain.Role;
import org.radon.reactivebookshop.user.domain.User;
import org.radon.reactivebookshop.user.infrastructure.entity.UserEntity;
import org.radon.reactivebookshop.user.infrastructure.repository.UserCrudRepository;
import org.radon.reactivebookshop.user.presentation.dto.LoginRequest;
import org.radon.reactivebookshop.user.presentation.dto.LoginResponse;
import org.radon.reactivebookshop.user.presentation.dto.SignUpRequest;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

@Repository
public class AuthenticationRepositoryImp implements AuthenticationRepository {

    private final UserDetailsService userDetailsService;
    private final UserCrudRepository crudRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthenticationRepositoryImp(UserDetailsService userDetailsService, UserCrudRepository crudRepository, PasswordEncoder passwordEncoder) {
        this.userDetailsService = userDetailsService;
        this.crudRepository = crudRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public Mono<UserDetails> login(LoginRequest loginRequest) {
        return userDetailsService.findByUsername(loginRequest.email());
    }

    @Override
    public Mono<UserDetails> singUp(SignUpRequest request) {

        if(!request.email().contains("@")){
            throw new WrongEmailException();
        }


        Mono<Boolean> existedUser = crudRepository.findByEmail(request.email()).flatMap( existed ->
                Mono.error(new UserAlreadyExistException())
        ).thenReturn(true);



        return existedUser.flatMap(userEntity -> crudRepository.save(new UserEntity(
                request.firstName(),
                request.lastName(),
                request.email(),
                Role.USER,
                passwordEncoder.encode(request.password())
        )).map(saved -> new User.Builder()
                .setId(saved.getId())
                .setRole(saved.getRole())
                .setEmail(saved.getEmail())
                .setFirstName(saved.getFirstName())
                .setLastName(saved.getLastName())
                .build())
        );


    }

}
