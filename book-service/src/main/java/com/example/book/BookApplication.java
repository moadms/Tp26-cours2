package com.example.book;

import com.example.book.entity.Book;
import com.example.book.repository.BookRepository;
import com.example.book.service.BookPricingService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@SpringBootApplication
@RestController
public class BookApplication {

    private final BookRepository repository;
    private final BookPricingService pricingService;

    public BookApplication(BookRepository repository, BookPricingService pricingService) {
        this.repository = repository;
        this.pricingService = pricingService;
    }

    public static void main(String[] args) {
        SpringApplication.run(BookApplication.class, args);
    }

    @Bean
    CommandLineRunner init(BookRepository repo) {
        return args -> {
            if (repo.count() == 0) {
                repo.save(new Book("Clean Architecture", "Robert C. Martin", 10));
            }
        };
    }

    @GetMapping("/api/books")
    public List<Book> all() {
        return repository.findAll();
    }

    @GetMapping("/api/books/{id}/details")
    public Map<String, Object> details(@PathVariable Long id) {
        return pricingService.getBookWithPrice(id);
    }
}
