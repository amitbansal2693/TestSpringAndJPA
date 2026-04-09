package com.example.service;

import org.springframework.stereotype.Service;

@Service
public class OrderService {

    public void placeOrder(String productId) {
        System.out.println("Placing order for product: " + productId);
        // simulate delay
        try { Thread.sleep(100); } catch (InterruptedException e) {}
    }

    public void cancelOrder() {
        System.out.println("Cancelling order...");
        throw new RuntimeException("Something went wrong while cancelling!");
    }

    public void processPayment() {
        System.out.println("Processing payment...");
    }
}
