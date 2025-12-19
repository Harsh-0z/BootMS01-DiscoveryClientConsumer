package com.main.practice.bootms01discoveryclientconsumer.consumer;


import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Component

public class ProducerInvokerClient {

    private final DiscoveryClient discoveryClient;
    private final RestTemplate restTemplate;

    // Manually defining the constructor solves the "not initialized" error
    public ProducerInvokerClient(DiscoveryClient discoveryClient, RestTemplate restTemplate) {
        this.discoveryClient = discoveryClient;
        this.restTemplate = restTemplate;
    }

    public String invokeWishMsg(){
        // no need of url we will get it from the eurekaserver
        List<ServiceInstance> instances = discoveryClient.getInstances("BootMS01-DiscoveryClientProducer");

        //pick instance manually
        ServiceInstance instance = instances.get(0);

        String endpoint = instance.getUri()+"/wish-api/display";
        //from instance, we are getting the url
        ResponseEntity<String> response = restTemplate.exchange(endpoint, HttpMethod.GET,null,String.class);


         return response.getBody();



    }



}
