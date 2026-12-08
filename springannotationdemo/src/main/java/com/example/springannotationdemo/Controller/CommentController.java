package com.example.springannotationdemo.Controller;

import com.example.springannotationdemo.Entity.Post;
import com.example.springannotationdemo.Entity.User;
import jakarta.annotation.PostConstruct;
import org.springframework.context.annotation.Scope;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/comment")
@Scope("request")
public class CommentController {

     Post post;
     User user;
    public CommentController(Post post, User user) {
        this.post = post;
        this.user = user;

        System.out.println("comment Controller Init");
    }

    @PostConstruct
    public void init() {
        System.out.println("Post Controller Hashcode : " + this.hashCode() +
                "User Object Hashcode : " + user.hashCode() +
                "Post Object Hashcode : " + post.hashCode());
    }

    @GetMapping(path = "/fetchComment")
    public ResponseEntity<String> getUserDetails() {
        System.out.println("Fetch user api");
        return ResponseEntity.status(HttpStatus.OK).body("OK");
    }
}
