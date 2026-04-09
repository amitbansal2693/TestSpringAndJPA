package com.example.lifecycle;

//springbootapplication mai clas and method invoking battery class


import org.springframework.beans.factory.BeanFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LifeCycle {
    //program for spring boot starter class and life cycle of spring bean
    //create spring boot starter class
     public static void main(String[] args) {
         System.out.println("Spring boot applicatin main class method:");

         var container = SpringApplication.run(LifeCycle.class, args);
         Battery battery = container.getBean(Battery.class);
         Car car= container.getBean(Car.class);
         System.out.println("Get Battery from container: " + battery + " and CarBean from container: " + car);

     }

     //write sample calculator method
     public int add(int a, int b) {
         return a + b;

     }
}
