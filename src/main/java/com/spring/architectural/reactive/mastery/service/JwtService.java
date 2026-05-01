package com.spring.architectural.reactive.mastery.service;

import com.spring.architectural.reactive.mastery.presentation.dto.UserResponse;
import reactor.core.publisher.Mono;

public interface JwtService {
    String generateJwt(String subject);
    Mono<Boolean> validateJwt(String token);
    String extractTokenSubject(String token);
}
