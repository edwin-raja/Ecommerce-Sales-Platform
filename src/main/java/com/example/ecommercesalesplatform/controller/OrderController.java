package com.example.ecommercesalesplatform.controller;

import com.example.ecommercesalesplatform.model.OrderEntity;
import com.example.ecommercesalesplatform.model.OrderItem;
import com.example.ecommercesalesplatform.model.Product;
import com.example.ecommercesalesplatform.service.OrderService;
import com.example.ecommercesalesplatform.service.ProductService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
public class OrderController {

    private final ProductService productService;
    private final OrderService orderService;

    public OrderController(ProductService productService, OrderService orderService) {
        this.productService = productService;
        this.orderService = orderService;
    }

    @GetMapping("/order/checkout")
    public String checkout(HttpSession session, Model model) {
        Map<Long, Map<String, Object>> cart = (Map<Long, Map<String, Object>>) session.getAttribute("cart");
        if (cart == null || cart.isEmpty()) return "redirect:/cart";
        double total = cart.values().stream().mapToDouble(e -> {
            Product p = (Product) e.get("product");
            int q = (int) e.get("quantity");
            return p.getPrice() * q;
        }).sum();
        model.addAttribute("total", total);
        return "checkout";
    }

    @PostMapping("/order/place")
    public String placeOrder(HttpSession session, @RequestParam String customerName, @RequestParam String customerEmail, Model model) {
        Map<Long, Map<String, Object>> cart = (Map<Long, Map<String, Object>>) session.getAttribute("cart");
        if (cart == null || cart.isEmpty()) return "redirect:/cart";
        List<OrderItem> items = new ArrayList<>();
        double total = 0;
        for (var e : cart.entrySet()) {
            Long pid = e.getKey();
            var map = e.getValue();
            Product p = (Product) map.get("product");
            int q = (int) map.get("quantity");
            OrderItem oi = OrderItem.builder()
                    .productId(pid)
                    .productName(p.getName())
                    .quantity(q)
                    .unitPrice(p.getPrice())
                    .build();
            items.add(oi);
            total += p.getPrice() * q;
        }
        OrderEntity order = OrderEntity.builder()
                .customerName(customerName)
                .customerEmail(customerEmail)
                .items(items)
                .total(total)
                .build();
        OrderEntity saved = orderService.placeOrder(order);
        session.removeAttribute("cart");
        model.addAttribute("order", saved);
        return "order-confirmation";
    }
}
