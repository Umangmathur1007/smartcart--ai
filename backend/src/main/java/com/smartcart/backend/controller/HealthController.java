package com.smartcart.backend.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {

    @GetMapping("/")
    public String home() {
        return "🚀 SmartCart AI Backend is Running!";
    }

    @GetMapping("/health")
    public String health() {
        return "Application is Healthy ✅";
    }
}