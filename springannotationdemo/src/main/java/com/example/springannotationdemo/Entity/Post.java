package com.example.springannotationdemo.Entity;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class Post {
    @Autowired
    private User user;

    public Post() {
        System.out.println("Post Initialized");
    }

    @PostConstruct
    public void init() {
        System.out.println("Post is initialized " + this.hashCode()); //hash code of the user
    }
}
