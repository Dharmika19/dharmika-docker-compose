package com.example.springbootdockerapp;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public String home() {
        return "Welcome to Spring Boot Docker Project!";
    }

    @GetMapping("/health")
    public String health() {
        return "Application is Running Successfully!";
    }
}
