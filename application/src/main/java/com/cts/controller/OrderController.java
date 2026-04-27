package com.cts.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderController {

    @Value("${order.id}")
    private String orderId;

    @GetMapping("/order")
    public String getOrderId() {
        return "Order ID from config: " + orderId;
    }
}
