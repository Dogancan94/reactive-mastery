package com.spring.architectural.reactive.mastery.infrastructure;

import com.spring.architectural.reactive.mastery.presentation.dto.UserResponse;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import reactor.core.publisher.Sinks;

@Configuration
public class SinksConfig {

    @Bean
    public Sinks.Many<UserResponse> userSink(){
       return Sinks.many().multicast().onBackpressureBuffer();
    }
}
