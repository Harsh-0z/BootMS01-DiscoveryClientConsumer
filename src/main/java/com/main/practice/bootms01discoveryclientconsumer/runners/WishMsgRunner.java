package com.main.practice.bootms01discoveryclientconsumer.runners;


import com.main.practice.bootms01discoveryclientconsumer.consumer.ProducerInvokerClient;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component

public class WishMsgRunner implements CommandLineRunner {
    private final ProducerInvokerClient  producerInvokerClient;

    public WishMsgRunner(ProducerInvokerClient producerInvokerClient) {
        this.producerInvokerClient = producerInvokerClient;
    }
    @Override
    public void run(String... args) throws Exception {
        // from 3 any random will be picked up and things will be executed.
        String result = producerInvokerClient.invokeWishMsg();
        System.out.println(result);
    }
}
