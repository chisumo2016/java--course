package com.chisumo.SpringBootApplicationDemo.Entity;

import org.springframework.stereotype.Component;

@Component
public class Order {

    public Order() {
        System.out.println("Initializing Order");
    }

    public void process() {
        System.out.println("processing order");
    }
}
