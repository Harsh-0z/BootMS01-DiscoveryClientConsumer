package com.main.practice.bootms01discoveryclientconsumer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class BootMs01DiscoveryClientConsumerApplication {

    public static void main(String[] args) {
        SpringApplication.run(BootMs01DiscoveryClientConsumerApplication.class, args);
    }

}
