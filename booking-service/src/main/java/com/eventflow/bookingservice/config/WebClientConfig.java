package com.eventflow.bookingservice.config;

import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {

    @Bean
    @LoadBalanced
    public WebClient.Builder webClientBuilder(){
        return WebClient.builder();
    }

    @Bean
    public WebClient userWebClient(){
        return webClientBuilder().baseUrl("http://user-service/api/user/").build();
    }

    @Bean
    public WebClient eventWebClient(){
        return webClientBuilder().baseUrl("http://event-microservice/api/event/").build();
    }



}
