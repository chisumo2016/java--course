package com.example.springannotationdemo.Entity;

import jakarta.annotation.PostConstruct;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("request")
public class Comment {

    public Comment() {
        System.out.println("Comment Initialized");
    }

    @PostConstruct
    public void init() {
        System.out.println("Comment is initialized " + this.hashCode()); //hash code of the user
    }
}
