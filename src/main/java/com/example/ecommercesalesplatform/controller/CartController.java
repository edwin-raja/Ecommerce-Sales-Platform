package com.example.ecommercesalesplatform.controller;

import com.example.ecommercesalesplatform.model.OrderEntity;
import com.example.ecommercesalesplatform.model.OrderItem;
import com.example.ecommercesalesplatform.model.Product;
import com.example.ecommercesalesplatform.service.OrderService;
import com.example.ecommercesalesplatform.service.ProductService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/cart")
public class CartController {

    private final ProductService productService;
    private final OrderService orderService;

    public CartController(ProductService productService, OrderService orderService) {
        this.productService = productService;
        this.orderService = orderService;
    }

    @PostMapping("/add")
    public String addToCart(@RequestParam Long productId, HttpSession session) {
        Map<Long, Map<String, Object>> cart = getCart(session);
        var p = productService.get(productId);
        if (p == null) return "redirect:/products";
        var entry = cart.get(productId);
        if (entry == null) {
            entry = new HashMap<>();
            entry.put("product", p);
            entry.put("quantity", 1);
            cart.put(productId, entry);
        } else {
            int qty = (int) entry.getOrDefault("quantity", 0);
            entry.put("quantity", qty + 1);
        }
        session.setAttribute("cart", cart);
        return "redirect:/products";
    }

    @GetMapping
    public String viewCart(HttpSession session, Model model) {
        Map<Long, Map<String, Object>> cart = getCart(session);
        model.addAttribute("cart", cart);
        double total = cart.values().stream()
                .mapToDouble(e -> {
                    Product prod = (Product) e.get("product");
                    int q = (int) e.get("quantity");
                    return prod.getPrice() * q;
                }).sum();
        model.addAttribute("total", total);
        return "cart";
    }

    @GetMapping("/remove")
    public String remove(@RequestParam Long productId, HttpSession session) {
        Map<Long, Map<String, Object>> cart = getCart(session);
        cart.remove(productId);
        session.setAttribute("cart", cart);
        return "redirect:/cart";
    }

    @PostMapping("/update")
    public String update(HttpSession session, @RequestParam Map<String, String> params) {
        Map<Long, Map<String, Object>> cart = getCart(session);
        for (var key : params.keySet()) {
            if (key.startsWith("qty_")) {
                Long id = Long.parseLong(key.substring(4));
                int qty = Integer.parseInt(params.get(key));
                if (qty <= 0) cart.remove(id);
                else {
                    var entry = cart.get(id);
                    if (entry != null) entry.put("quantity", qty);
                }
            }
        }
        session.setAttribute("cart", cart);
        return "redirect:/cart";
    }

    private Map<Long, Map<String, Object>> getCart(HttpSession session) {
        var obj = session.getAttribute("cart");
        if (obj instanceof Map) {
            return (Map<Long, Map<String, Object>>) obj;
        }
        var cart = new HashMap<Long, Map<String, Object>>();
        session.setAttribute("cart", cart);
        return cart;
    }
}
