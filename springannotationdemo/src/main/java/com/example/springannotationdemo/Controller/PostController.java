package com.example.springannotationdemo.Controller;

import com.example.springannotationdemo.Entity.Employee;
import com.example.springannotationdemo.Entity.Post;
import com.example.springannotationdemo.Entity.User;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@Scope("request")

public class PostController {
    @Autowired
     User user;
    @Autowired
    Post post;

    @Autowired
     Employee employee;

    public PostController() {
        System.out.println("Post Controller Init");
    }

    @PostConstruct
    public void init() {
        System.out.println("Post Controller Hashcode : " + this.hashCode() +
                "User Object Hashcode : " + user.hashCode() +
                "Post Object Hashcode : " + post.hashCode());
    }

    @GetMapping(path = "/fetchpost")
    public ResponseEntity<String> getPostDetails() {
        System.out.println("Fetch user api");
        return ResponseEntity.status(HttpStatus.OK).body("OK");
    }
}
