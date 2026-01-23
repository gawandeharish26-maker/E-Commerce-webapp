package com.ecommerce.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.CrossOrigin;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "http://localhost:3000")
public class ProductController {

    @GetMapping
    public List<Map<String, Object>> getProducts() {
        return Arrays.asList(
            Map.of("id", 1, "name", "Laptop", "price", 55000),
            Map.of("id", 2, "name", "Mobile", "price", 25000),
            Map.of("id", 3, "name", "Headphones", "price", 2000)
        );
    }
}

