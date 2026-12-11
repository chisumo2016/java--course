package com.chisumo.SpringBootApplicationDemo.Entity;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class User { //user is dependent on order

    final Order order;
    OnlineOrder onlineOrder;


    @Autowired
    public User(Order order, OnlineOrder onlineOrder) {

        this.onlineOrder = onlineOrder;
        this.order = order;
        System.out.println("Initializing User");
    }

}
//
//    @Autowired
//    public User(OnlineOrder onlineOrder) {
//
//        this.onlineOrder = onlineOrder;
//        System.out.println("Initializing User");
//    }

//Setter Injection
//    @Autowired
//    public void setOrder(Order order) {
//        this.order = order;
//    }
//
