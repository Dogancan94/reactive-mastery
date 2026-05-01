package com.spring.architectural.reactive.mastery.reactive;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

import java.time.Duration;

public class MonoAndFlux {
    public static void main(String[] args) {
        //Basic example
        // Tek bir veri sözü
        Mono<String> m = Mono.just("Sadece bir tane");
        // Birden fazla veri sözü
        Flux<Integer> f = Flux.just(1, 2, 3, 4, 5);

        //Intermediate example
        Flux<String> basket = Flux.just("elma", "armut", "muz")
                .filter(meyve -> meyve.length() > 3) // "muz" elendi
                .map(meyve -> meyve.toUpperCase())   // "ELMA", "ARMUT"
                .log(); // Akışın içindeki tüm sinyalleri (onNext, onSubscribe) konsola basar

        basket.subscribe();


    }

}
