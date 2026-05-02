package com.spring.architectural.reactive.mastery.reactive.section02;

import com.spring.architectural.reactive.mastery.reactive.common.Util;
import com.spring.architectural.reactive.mastery.reactive.section02.client.ExternalServiceClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class NonBlockingIO {

    private static final Logger log = LoggerFactory.getLogger(NonBlockingIO.class);


    public static void main(String[] args) {
        ExternalServiceClient client = new ExternalServiceClient();

        log.info("starting");

        for (int i = 0; i < 100; i++) {
            client.getProductName(i)
                    .subscribe(Util.subscriber());
        }

        Util.sleepSeconds(2);
    }
}
