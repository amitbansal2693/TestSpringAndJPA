package com.example.lifecycle;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.stereotype.Component;

@Component
public class Car implements InitializingBean, DisposableBean {

    public Car() {
        System.out.println("CarBean constructor called");
    }

    @Override
    public void afterPropertiesSet() throws Exception {
        System.out.println("CarBean afterPropertiesSet method called from interface InitializingBean.");
    }

    @Override
    public void destroy() throws Exception {
        System.out.println("CarBean destroy method called from Interface DisposableBean.");
    }
}
