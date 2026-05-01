package com.spring.architectural.reactive.mastery.presentation;

import com.spring.architectural.reactive.mastery.presentation.dto.CreateUserRequest;
import com.spring.architectural.reactive.mastery.presentation.dto.UserResponse;
import com.spring.architectural.reactive.mastery.service.UserService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PostAuthorize;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.net.URI;
import java.time.Duration;
import java.util.UUID;

@RestController
@RequestMapping("/users")
@AllArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping
    public Mono<ResponseEntity<UserResponse>> createUser(@RequestBody @Valid Mono<CreateUserRequest> createUserRequest) {
        return userService.createUser(createUserRequest).map(userResponse ->
                ResponseEntity
                        .status(HttpStatus.CREATED)
                        .location(URI.create("/users/" + userResponse.getId()))
                        .body(userResponse));
    }

    //@PreAuthorize("authentication.principal.equals(#userId.toString()) or hasRole('ROLE_ADMIN')")
    @PostAuthorize("returnObject.body != null and (returnObject.body.id.toString()).equals(authentication.principal)")
    @GetMapping("/{userId}")
    public Mono<ResponseEntity<UserResponse>> getUser(@PathVariable UUID userId) {

        return userService.findById(userId).map(userResponse ->
                ResponseEntity.status(HttpStatus.OK)
                        .location(URI.create("/users/" + userResponse.getId()))
                        .body(userResponse))
                .switchIfEmpty(Mono.just(ResponseEntity.status(HttpStatus.NOT_FOUND).build()));
    }

    @GetMapping
    public Flux<UserResponse> getUsers(@RequestParam(value = "offset", defaultValue = "0") int offset,
                                                       @RequestParam(value = "limit", defaultValue = "15") int limit) {
        return userService.findAllBy(offset, limit);
    }

    @GetMapping(value = "/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<UserResponse> streamUsers(){
        return userService.streamUser();
    }
}
