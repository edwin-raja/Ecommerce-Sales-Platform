package com.example.ecommercesalesplatform;

import com.example.ecommercesalesplatform.model.Product;
import com.example.ecommercesalesplatform.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner init(ProductRepository productRepository) {
        return args -> {
            if (productRepository.count() == 0) {
                productRepository.save(Product.builder().name("T-Shirt").description("Comfortable cotton t-shirt").price(19.99).stock(50).build());
                productRepository.save(Product.builder().name("Jeans").description("Slim fit jeans").price(49.99).stock(30).build());
                productRepository.save(Product.builder().name("Sneakers").description("Running sneakers").price(79.99).stock(20).build());
            }
        };
    }
}
