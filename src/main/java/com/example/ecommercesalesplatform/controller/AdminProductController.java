package com.example.ecommercesalesplatform.controller;

import com.example.ecommercesalesplatform.model.Product;
import com.example.ecommercesalesplatform.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class AdminProductController {

    private final ProductService productService;

    public AdminProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/admin/products")
    public String list(Model model) {
        List<Product> products = productService.listAll();
        model.addAttribute("products", products);
        return "admin-products";
    }

    @GetMapping("/admin/products/new")
    public String newForm(Model model) {
        model.addAttribute("product", new Product());
        return "product-form";
    }

    @GetMapping("/admin/products/edit")
    public String editForm(@RequestParam Long id, Model model) {
        Product p = productService.get(id);
        model.addAttribute("product", p);
        return "product-form";
    }

    @PostMapping("/admin/products/save")
    public String save(@RequestParam(required = false) Long id,
                       @RequestParam String name,
                       @RequestParam(required = false) String description,
                       @RequestParam double price,
                       @RequestParam int stock) {
        Product p = id == null ? new Product() : productService.get(id);
        p.setName(name);
        p.setDescription(description);
        p.setPrice(price);
        p.setStock(stock);
        productService.save(p);
        return "redirect:/admin/products";
    }

    @GetMapping("/admin/products/delete")
    public String delete(@RequestParam Long id) {
        productService.delete(id);
        return "redirect:/admin/products";
    }
}
