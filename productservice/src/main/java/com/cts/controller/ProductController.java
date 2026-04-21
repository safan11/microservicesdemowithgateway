package com.cts.controller;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/products")
public class ProductController {

    private static final Map<String, Double> products = Map.of(
        "Laptop", 80000.0,
        "Phone", 40000.0,
        "Tablet", 25000.0
    );

    @GetMapping
    public Map<String, Double> getAllProducts() {
        return products;
    }

    @GetMapping("/{name}")
    public Double getProductPrice(@PathVariable String name) {
        return products.getOrDefault(name, 0.0);
    }
}
