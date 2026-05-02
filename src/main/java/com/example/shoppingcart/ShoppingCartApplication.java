package com.example.shoppingcart;

import com.example.shoppingcart.model.Product;
import com.example.shoppingcart.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.math.BigDecimal;

@SpringBootApplication
public class ShoppingCartApplication {

    public static void main(String[] args) {
        SpringApplication.run(ShoppingCartApplication.class, args);
    }

    @Bean
    CommandLineRunner seedProducts(ProductRepository productRepository) {
        return args -> {
            if (productRepository.count() == 0) {
                productRepository.save(new Product(null, "P1001", "Laptop", "Lightweight laptop", new BigDecimal("69999")));
                productRepository.save(new Product(null, "P1002", "Headphones", "Noise-cancelling headphones", new BigDecimal("8999")));
                productRepository.save(new Product(null, "P1003", "Mouse", "Wireless ergonomic mouse", new BigDecimal("1499")));
            }
        };
    }
}
