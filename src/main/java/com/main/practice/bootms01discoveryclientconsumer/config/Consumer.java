package com.main.practice.bootms01discoveryclientconsumer.config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class Consumer {

    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }


}
