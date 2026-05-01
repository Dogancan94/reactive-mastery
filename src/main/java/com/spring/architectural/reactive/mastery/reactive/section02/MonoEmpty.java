package com.spring.architectural.reactive.mastery.reactive.section02;

import com.spring.architectural.reactive.mastery.reactive.common.Util;
import reactor.core.publisher.Mono;

public class MonoEmpty {
    public static void main(String[] args) {
        Mono<String> usernameMono = getUsername(3);
        usernameMono.subscribe(Util.subscriber());

        getUsername(2).subscribe(System.out::println, err -> {});
    }

    private static Mono<String> getUsername(int userId){
        return switch (userId){
            case 1 -> Mono.just("Sam");
            case 2 -> Mono.just("Victor");
            case 3 -> Mono.empty();
            default -> Mono.error(new RuntimeException("Invalid Input"));
        };
    }
}
