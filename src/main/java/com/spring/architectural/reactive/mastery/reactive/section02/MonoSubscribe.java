package com.spring.architectural.reactive.mastery.reactive.section02;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Mono;

public class MonoSubscribe {
    private static final Logger log = LoggerFactory.getLogger(MonoSubscribe.class);

    public static void main(String[] args) {
        Mono<Integer> mono = Mono.just(1)
                .map(i -> i * 2);

        mono.subscribe(i -> log.info("received: {}", i),
                err -> log.error("Error ", err),
                () -> log.info("completed"),
                subscription -> subscription.request(2));
    }
}
