package com.chisumo.SpringBootApplicationDemo.Entity;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class User { //user is dependent on order
    //Order order = new Order(); //u cant instantiate an interface / tight coupling

    //Order order = new OnlineOrder(); //concreate implementation to avoid tight coupling

    @Autowired
    Order order;

    public User() {

        System.out.println("Initializing User");
    }

    public  void process(){
        order.process();
    }

    public  static void main(String[] args){
        User user = new User();
        user.process();
    }
}
