package com.spring.architectural.reactive.mastery.service;

import com.spring.architectural.reactive.mastery.data.dao.UserRepository;
import com.spring.architectural.reactive.mastery.data.entity.User;
import com.spring.architectural.reactive.mastery.presentation.dto.CreateUserRequest;
import com.spring.architectural.reactive.mastery.presentation.dto.UserResponse;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.publisher.Sinks;
import reactor.core.scheduler.Schedulers;

import java.util.ArrayList;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserServiceImp implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final Sinks.Many<UserResponse> userSink;

    @Override
    public Mono<UserResponse> createUser(Mono<CreateUserRequest> createUserMono) {
        return createUserMono
                .flatMap(this::convertToEntity)
                .flatMap(userRepository::save)
                .mapNotNull(this::convertToUserResponse)
                .doOnSuccess(savedUser -> userSink.tryEmitNext(savedUser));
    }

    @Override
    public Mono<UserResponse> findById(UUID userId) {
        return userRepository.findById(userId).mapNotNull(this::convertToUserResponse);
    }

    @Override
    public Flux<UserResponse> findAllBy(int page, int limit) {
        Pageable pageable = PageRequest.of(page, limit);
        return userRepository.findAllBy(pageable).mapNotNull(this::convertToUserResponse);
    }

    @Override
    public Flux<UserResponse> streamUser() {
        return userSink.asFlux()
                .publish()
                .autoConnect(1);
    }

    private Mono<User> convertToEntity(CreateUserRequest createUserRequest) {
        return Mono.fromCallable(() -> {
            User user = new User();
            BeanUtils.copyProperties(createUserRequest, user);
            user.setPassword(this.passwordEncoder.encode(createUserRequest.getPassword()));
            return user;
        }).subscribeOn(Schedulers.boundedElastic());
    }

    private UserResponse convertToUserResponse(User user) {
        UserResponse response = new UserResponse();
        BeanUtils.copyProperties(user, response);
        return response;
    }

    @Override
    public Mono<UserDetails> findByUsername(String email) {
        return userRepository.findByEmail(email).map(userEntity ->
                org.springframework.security.core.userdetails.User
                        .withUsername(userEntity.getEmail())
                        .password(userEntity.getPassword())
                        .authorities(new ArrayList<>()).build()
        );
    }
}
