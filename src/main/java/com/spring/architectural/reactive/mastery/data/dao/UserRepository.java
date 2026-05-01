package com.spring.architectural.reactive.mastery.data.dao;

import com.spring.architectural.reactive.mastery.data.entity.User;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

public interface UserRepository extends ReactiveCrudRepository<User, UUID> {
    Flux<User> findAllBy(Pageable pageable);
    Mono<User> findByEmail(String email);
}
