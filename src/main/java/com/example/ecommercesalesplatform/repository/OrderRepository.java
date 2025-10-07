package com.example.ecommercesalesplatform.repository;

import com.example.ecommercesalesplatform.model.OrderEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<OrderEntity, Long> {
}
