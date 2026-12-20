package com.example.book.service;

import com.example.book.entity.Book;
import com.example.book.repository.BookRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Service
public class BookPricingService {

    private final BookRepository repository;
    private final RestTemplate restTemplate = new RestTemplate();

    @Value("${app.pricing.url:http://localhost:8081}")
    private String pricingUrl;

    public BookPricingService(BookRepository repository) {
        this.repository = repository;
    }

    @CircuitBreaker(name = "pricing", fallbackMethod = "fallbackPrice")
    @Retry(name = "pricing")
    public Map<String, Object> getBookWithPrice(Long id) {
        Book book = repository.findById(id).orElseThrow();
        @SuppressWarnings("unchecked")
        Map<String, Object> priceResp = restTemplate.getForObject(pricingUrl + "/api/prices/" + id, Map.class);
        return Map.of("book", book, "price", priceResp != null ? priceResp.get("price") : 0.0, "source", "pricing-service");
    }

    public Map<String, Object> fallbackPrice(Long id, Throwable t) {
        Book book = repository.findById(id).orElseThrow();
        return Map.of("book", book, "price", 99.0, "source", "fallback-resilience4j");
    }
}
