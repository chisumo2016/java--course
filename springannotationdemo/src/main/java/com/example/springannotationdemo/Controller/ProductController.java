package com.example.springannotationdemo.Controller;

import com.example.springannotationdemo.Entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/product/v1")
public class ProductController {
    @Autowired
    User user;




    @GetMapping("/getProduct/{productId}")
    public ResponseEntity<String> getBookById(@PathVariable Integer  bookId){
        return ResponseEntity.ok("Product");
    }
}
