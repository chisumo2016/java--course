package com.example.springannotationdemo.Repository;

import org.springframework.stereotype.Repository;

@Repository
public class EmployeeRepository {

    public String getEmployeeName(){
        //db operation - get employee from db
        return "John";
    }
}
