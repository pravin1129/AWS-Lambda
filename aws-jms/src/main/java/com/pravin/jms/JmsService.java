package com.example.mq.service;

import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    public void process(String message) {

        System.out.println("Processing: " + message);

        // Database operation
        // REST API call
        // Business logic

        if (message.contains("FAIL")) {
            throw new RuntimeException("Payment processing failed");
        }
    }
}