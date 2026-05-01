package com.spring.architectural.reactive.mastery.reactive.section01.publisher;

import com.github.javafaker.Faker;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SubscriptionImpl implements Subscription {

    private static final Logger log = LoggerFactory.getLogger(SubscriptionImpl.class);
    private static final int MAX_ITEMS = 10;
    private int count = 0;
    private final Faker faker;
    private final Subscriber<? super String> subscriber;
    private boolean isCancelled;

    public SubscriptionImpl(Subscriber<? super String> subscriber) {
        this.faker = Faker.instance();
        this.subscriber = subscriber;
    }

    @Override
    public void request(long requested) {
        if (isCancelled) {
            return;
        }

        if(requested > MAX_ITEMS){
            this.subscriber.onError(new RuntimeException("Validation Failed"));
            this.isCancelled = true;
            return;
        }

        log.info("Subscriber has requested {} items", requested);
        for (int i = 0; i < requested && count < MAX_ITEMS; i++) {
            this.subscriber.onNext(this.faker.internet().emailAddress());
            count++;
        }
        if(count == MAX_ITEMS) {
            log.info("No more data to produce");
            this.subscriber.onComplete();
            this.isCancelled = true;
        }
    }

    @Override
    public void cancel() {
        log.info("Subscriber has cancelled");
        this.isCancelled = true;
    }
}
