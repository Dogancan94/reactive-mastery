package com.spring.architectural.reactive.mastery.service;

import com.spring.architectural.reactive.mastery.presentation.dto.CreateUserRequest;
import com.spring.architectural.reactive.mastery.presentation.dto.UserResponse;
import org.springframework.security.core.userdetails.ReactiveUserDetailsService;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

public interface UserService extends ReactiveUserDetailsService {
   Mono<UserResponse> createUser(Mono<CreateUserRequest> createUser);
   Mono<UserResponse> findById(UUID userId);
   Flux<UserResponse> findAllBy(int page, int limit);
   Flux<UserResponse> streamUser();
}
