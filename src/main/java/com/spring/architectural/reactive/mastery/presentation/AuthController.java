package com.spring.architectural.reactive.mastery.presentation;

import com.spring.architectural.reactive.mastery.presentation.dto.AuthenticationRequest;
import com.spring.architectural.reactive.mastery.service.AuthenticationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationService authenticationService;

    @PostMapping("/login")
    public Mono<ResponseEntity<Object>> login(@RequestBody Mono<AuthenticationRequest> request){
        return request.flatMap(auth -> authenticationService
                .authenticate(auth.getEmail(), auth.getPassword()))
                .map(authMap -> ResponseEntity.ok()
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + authMap.get("token"))
                        .header("UserId", authMap.get("userId"))
                        .build());

    }

}
