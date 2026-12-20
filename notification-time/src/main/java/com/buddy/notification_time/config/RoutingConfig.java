package com.buddy.notification_time.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class RoutingConfig {
    @Bean
    public RestClient restClient(){
        return RestClient.builder().build();
    }
}
