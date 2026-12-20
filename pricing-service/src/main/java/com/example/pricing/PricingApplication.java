package com.example.pricing;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@SpringBootApplication
@RestController
public class PricingApplication {
    public static void main(String[] args) {
        SpringApplication.run(PricingApplication.class, args);
    }

    @GetMapping("/api/prices/{bookId}")
    public Map<String, Object> getPrice(@PathVariable Long bookId) {
        return Map.of("bookId", bookId, "price", 150.0 + (bookId * 10));
    }
}
