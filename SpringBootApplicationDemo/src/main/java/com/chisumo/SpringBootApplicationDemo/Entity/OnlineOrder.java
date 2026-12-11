package com.chisumo.SpringBootApplicationDemo.Entity;

import org.springframework.stereotype.Component;

@Component
public class OnlineOrder{

    public OnlineOrder() {
        System.out.println("Init OnlineOrder");
    }

//    public static void main(String[] args) {
//        User user = new User();
//        Order order = new Order();
//        user.setOrder(order);
//    }
}
