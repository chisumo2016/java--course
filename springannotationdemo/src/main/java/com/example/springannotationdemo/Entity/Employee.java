package com.example.springannotationdemo.Entity;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Employee {
    String name;
    Integer empId;
    String  department;

    @Autowired
    User user;

    public Employee() {
        System.out.println("Employee Initiated");
    }

    @PostConstruct
    public void init() {
        System.out.println("Employee Object Hashcode: " + this.hashCode()); //hash code of the user
    }
}
