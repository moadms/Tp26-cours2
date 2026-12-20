package com.example.book;

import com.example.book.service.BookPricingService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class BookApplicationTests {
    @Autowired
    private BookPricingService pricingService;

    @Test
    void shouldFallbackWhenPricingServiceIsDown() {
        Map<String, Object> result = pricingService.getBookWithPrice(1L);
        assertThat(result.get("source")).isEqualTo("fallback-resilience4j");
        assertThat(result.get("price")).isEqualTo(99.0);
    }
}
