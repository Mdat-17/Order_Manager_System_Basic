package com.example.order_manager_system.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class RestClientConfig {

    @Bean
    public RestClient.Builder OrderClient(){
        return RestClient.builder()
            .baseUrl("http://localhost:8080");
    }
}
