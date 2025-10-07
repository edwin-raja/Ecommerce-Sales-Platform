package com.example.ecommercesalesplatform.controller;

import com.example.ecommercesalesplatform.model.OrderEntity;
import com.example.ecommercesalesplatform.model.Product;
import com.example.ecommercesalesplatform.service.OrderService;
import com.example.ecommercesalesplatform.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ApiController {

    private final ProductService productService;
    private final OrderService orderService;

    public ApiController(ProductService productService, OrderService orderService) {
        this.productService = productService;
        this.orderService = orderService;
    }

    @GetMapping("/products")
    public List<Product> products() {
        return productService.listAll();
    }

    @GetMapping("/products/{id}")
    public ResponseEntity<Product> getProduct(@PathVariable Long id) {
        var p = productService.get(id);
        return p == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(p);
    }

    @PostMapping("/products")
    public ResponseEntity<Product> createProduct(@RequestBody Product p) {
        Product saved = productService.save(p);
        return ResponseEntity.ok(saved);
    }

    @PutMapping("/products/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable Long id, @RequestBody Product p) {
        var existing = productService.get(id);
        if (existing == null) return ResponseEntity.notFound().build();
        existing.setName(p.getName());
        existing.setDescription(p.getDescription());
        existing.setPrice(p.getPrice());
        existing.setStock(p.getStock());
        productService.save(existing);
        return ResponseEntity.ok(existing);
    }

    @DeleteMapping("/products/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        productService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/orders")
    public ResponseEntity<List<OrderEntity>> listOrders() {
        return ResponseEntity.ok(orderService.getAllOrders());
    }

    @PostMapping("/orders")
    public ResponseEntity<OrderEntity> placeOrder(@RequestBody OrderEntity order) {
        OrderEntity saved = orderService.placeOrder(order);
        return ResponseEntity.ok(saved);
    }
}
