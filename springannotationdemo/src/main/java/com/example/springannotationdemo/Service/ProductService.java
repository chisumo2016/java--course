package com.example.springannotationdemo.Service;

import org.springframework.stereotype.Component;

@Component
public class ProductService { // POJO
    public ProductService(){
        System.out.println("ProductService");
    }
}
