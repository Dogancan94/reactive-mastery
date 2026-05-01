package com.spring.architectural.reactive.mastery.reactive.section02;

import com.spring.architectural.reactive.mastery.reactive.common.Util;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Mono;

import java.util.List;

public class MonoLazy {
    private static final Logger log = LoggerFactory.getLogger(LazyStream.class);

    public static void main(String[] args) {
        List<Integer> list = List.of(1,2,3);
        Mono.fromSupplier(() -> sum(list)).subscribe(Util.subscriber());

        Mono.fromCallable(() -> sum(list)).subscribe(Util.subscriber());
    }

    private static int sum(List<Integer> list){
        log.info("finding the sum of {}", list);
        return list.stream().mapToInt(a -> a).sum();
    }
}
