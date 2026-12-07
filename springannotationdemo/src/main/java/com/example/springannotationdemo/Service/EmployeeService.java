package com.example.springannotationdemo.Service;
/*Business logic*/

import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

    public String getEmployee() {
        return "Employee";
    }
}
