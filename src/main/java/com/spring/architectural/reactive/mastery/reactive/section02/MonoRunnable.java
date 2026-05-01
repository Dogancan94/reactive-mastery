package com.spring.architectural.reactive.mastery.reactive.section02;

import com.spring.architectural.reactive.mastery.reactive.common.Util;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Mono;

import java.util.concurrent.CompletableFuture;

public class MonoRunnable {

    private static final Logger log = LoggerFactory.getLogger(MonoRunnable.class);

    public static void main(String[] args) {
        getProductName(2).subscribe(Util.subscriber());

        Mono.fromFuture(MonoRunnable::getName).subscribe(Util.subscriber());
        Util.sleepSeconds(1);
    }

    private static Mono<String> getProductName(int productId){
        if(productId == 1) {
            return Mono.fromSupplier(() -> Util.faker().commerce().productName());
        }
        return Mono.fromRunnable(() -> notifyBusiness(productId));
    }

    private static void notifyBusiness(int productId) {
        log.info("Notifying Business on unavailable product {}", productId);
    }

    private static CompletableFuture<String> getName(){
        return CompletableFuture.supplyAsync(() -> {
            log.info("generating name");
            return Util.faker().name().firstName();
        });
    }

}
