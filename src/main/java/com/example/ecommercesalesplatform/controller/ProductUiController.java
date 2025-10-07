package com.example.ecommercesalesplatform.controller;

import com.example.ecommercesalesplatform.model.Product;
import com.example.ecommercesalesplatform.service.ProductService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Map;

@Controller
public class ProductUiController {

    private final ProductService productService;

    public ProductUiController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/products")
    public String products(Model model, HttpSession session) {
        var products = productService.listAll();
        model.addAttribute("products", products);

        var cart = session.getAttribute("cart");
        int count = 0;
        if (cart instanceof Map) {
            var map = (Map<Long, Object>) cart;
            count = map.values().stream().mapToInt(v -> {
                try {
                    var m = (java.util.Map) v;
                    return (int) m.getOrDefault("quantity", 0);
                } catch (Exception e) { return 0; }
            }).sum();
        }
        model.addAttribute("cartCount", count);
        return "products";
    }
}
