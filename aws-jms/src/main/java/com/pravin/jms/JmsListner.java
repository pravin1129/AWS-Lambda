package com.example.mq.listener;

import lombok.extern.slf4j.Slf4j;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class PaymentMessageListener {

    @JmsListener(
            destination = "PAYMENT_QUEUE",
            containerFactory = "jmsListenerContainerFactory"
    )
    public void receiveMessage(String message) {

        log.info("Received message: {}", message);

        processMessage(message);

        log.info("Message processed successfully");
    }

    private void processMessage(String message) {

        // Business logic

        log.info("Processing payment message");
    }
}