package com.spring.architectural.reactive.mastery.reactive.section02;

import com.spring.architectural.reactive.mastery.reactive.section01.subscriber.SubscriberImpl;
import org.reactivestreams.Publisher;
import reactor.core.publisher.Mono;

public class MonoJust {
    public static void main(String[] args) {
        Mono<String> mono = Mono.just("dogancan");
        Publisher<String> mono2 = Mono.just("damla");

        SubscriberImpl subscriber = new SubscriberImpl();
        mono.subscribe(subscriber);
        subscriber.getSubscription().request(10);
        subscriber.getSubscription().request(10);
        subscriber.getSubscription().cancel();

        save(Mono.just("dogancan"));
    }

    private static void save(Publisher<String> publisher){

    }
}
