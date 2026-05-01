package com.spring.architectural.reactive.mastery.reactive.section02;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.stream.Stream;

public class LazyStream {

    private static final Logger log = LoggerFactory.getLogger(LazyStream.class);

    public static void main(String[] args) {
        //Behavior of the stream is lazy by default.
        Stream.of(1)
                .peek(i -> log.info("receive: {}", 1))
                .toList();
    }

}
