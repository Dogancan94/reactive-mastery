package com.spring.architectural.reactive.mastery.reactive;

import reactor.core.publisher.Flux;

import java.util.List;

public class MainApp {
    public static void main(String[] args) {

        // Imperative: Liste hazır olana kadar bekleriz
        List<String> names = List.of("Ali", "Veli");
        names.forEach(System.out::println);

// Reactive: Flux bir Publisher'dır. Veri akmaya başladığında tepki veririz.
        Flux<String> nameFlux = Flux.just("Ali", "Veli", "Can", "Ahmet")
                .map(String::toUpperCase) // Veriyi dönüştür (Operator)
                .filter(name -> name.startsWith("A")); // Filtrele

// subscribersız hiçbir şey çalışmaz! (Önemli kural)
        nameFlux.subscribe(System.out::println);
    }
}
