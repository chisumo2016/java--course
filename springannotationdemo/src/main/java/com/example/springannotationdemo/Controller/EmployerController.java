package com.example.springannotationdemo.Controller;

import com.example.springannotationdemo.Entity.Employee;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@RestController
public class EmployerController {

    @GetMapping(path = "/employer")
    public String getEmployer() {
        return "Employer";
    }

    @PostMapping("/addEmployee")
    public String addEmployee(Employee employee) {
        return "Employee added";
    }


    @PutMapping (path = "/updateEmployee")
    public String updateEmployee(Employee employee) {
        return "Employee updated";
    }

    @DeleteMapping(path = "/deleteeEmployee")
    public String deleteEmployee(Employee employee) {
        return "Employee deleted";
    }


}
