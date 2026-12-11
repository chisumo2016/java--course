package com.chisumo.SpringBootApplicationDemo.Entity;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
public class User { //user is dependent on order

    Order order;

    @Autowired
    public User(@Qualifier("onlineOrder") Order order ) {
        this.order = order;

        System.out.println("Initializing User");
    }

//    @PostConstruct
//    public  void init() {
//        order.setOrder(this);
//    }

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
