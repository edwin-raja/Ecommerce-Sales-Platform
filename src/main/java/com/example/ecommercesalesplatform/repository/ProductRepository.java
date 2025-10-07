package com.example.ecommercesalesplatform.repository;

import com.example.ecommercesalesplatform.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
