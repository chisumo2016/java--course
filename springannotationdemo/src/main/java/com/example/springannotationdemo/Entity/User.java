package com.example.springannotationdemo.Entity;

import jakarta.annotation.PostConstruct;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
//@Scope("singleton")
@Scope("prototype")

public class User {

    public User() {
        System.out.println("User Initialized");
    }

    @PostConstruct
    public void init() {
        System.out.println("User is initialized " + this.hashCode()); //hash code of the user
    }
}
