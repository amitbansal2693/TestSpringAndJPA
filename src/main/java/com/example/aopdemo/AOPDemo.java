package com.example.aopdemo;

import com.example.service.OrderService;
import jakarta.annotation.PostConstruct;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

@SpringBootApplication
public class AOPDemo {
    public static void main(String[] args) {
        SpringApplication.run(AOPDemo.class, args);
    }

    @PostConstruct
    public void test() {
        var ctx = new AnnotationConfigApplicationContext(AOPDemo.class);
        var orderService = ctx.getBean(OrderService.class);

        orderService.placeOrder("P123");
        orderService.processPayment();
        try {
            orderService.cancelOrder();
        } catch (Exception e) {
            System.out.println("Exception handled in app: " + e.getMessage());
        }
    }

}