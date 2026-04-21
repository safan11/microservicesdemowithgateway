package com.cts.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cts.client.ProductClient;


@RestController
@RequestMapping("/orders")
public class OrderController {

	@Autowired
	ProductClient productClient;
	
    // 1. Get all orders
    @GetMapping
    public List<String> getAllOrders() {
        return List.of("Order1", "Order2", "Order3");
    }

    // 2. Get order by ID
    @GetMapping("/{id}")
    public String getOrderById(@PathVariable String id) {
        return "Order details for ID: " + id;
    }
    
    @GetMapping("/bill/{product}/{qty}")
    public String calculateBill(@PathVariable String product, @PathVariable int qty) {
        Double price = productClient.getProductPrice(product);
        Double total = price * qty;
        return "Bill for " + qty + " " + product + "(s): ₹" + total;
    }
}
