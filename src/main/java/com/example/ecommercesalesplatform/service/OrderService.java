package com.example.ecommercesalesplatform.service;

import com.example.ecommercesalesplatform.model.OrderEntity;
import com.example.ecommercesalesplatform.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class OrderService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public OrderEntity placeOrder(OrderEntity order) {
        order.setCreatedAt(LocalDateTime.now());
        return orderRepository.save(order);
    }

    public java.util.List<OrderEntity> getAllOrders() {
        return orderRepository.findAll();
    }
}
