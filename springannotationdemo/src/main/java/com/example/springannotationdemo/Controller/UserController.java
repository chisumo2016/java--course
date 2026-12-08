package com.example.springannotationdemo.Controller;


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

@Scope("prototype")
//@Scope("session")
public class UserController {

    @Autowired
    User user;

    public UserController() {
        System.out.println("User Controller Init");
    }

    @PostConstruct
    public  void init() {
        System.out.println("User Controller is initialized " +this.hashCode()+
                "User Object Hashcode" + user.hashCode());
    }

    @GetMapping(path = "/fetchuser")
    public ResponseEntity<String> getUserDetails() {
        System.out.println("Fetch user api");
        return ResponseEntity.status(HttpStatus.OK).body("OK");
    }
}
