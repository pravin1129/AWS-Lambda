package com.aws.awslambda.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class TriggerController {

    @GetMapping("/trigger")
    public ResponseEntity<String> trigger() {

        System.out.println("Lambda Triggered Successfully");

        return ResponseEntity.ok("Spring Boot API Triggered Successfully");
    }
}
