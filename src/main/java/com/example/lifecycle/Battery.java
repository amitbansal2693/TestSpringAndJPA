package com.example.lifecycle;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

@Component
public class Battery {

    //constructor
    public Battery() {
        System.out.println("Battery constructor called");
    }
    //spring bean init method
    @PostConstruct
    public void init() {
        System.out.println("Battery init method called");
    }

        //spring bean destroy method
    @PreDestroy
    public void destroy() {
        System.out.println("Battery destroy method called");
    }
}
