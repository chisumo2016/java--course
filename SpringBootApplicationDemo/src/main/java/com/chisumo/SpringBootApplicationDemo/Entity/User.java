package com.chisumo.SpringBootApplicationDemo.Entity;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class User { //user is dependent on order

    Order order;

    @Autowired
    public void setOrder(Order order) {
        this.order = order;
    }

    public User() {

        System.out.println("Initializing User");
    }

}
