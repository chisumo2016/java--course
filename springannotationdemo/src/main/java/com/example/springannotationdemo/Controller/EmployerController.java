package com.example.springannotationdemo.Controller;

import com.example.springannotationdemo.Entity.Employee;
import com.example.springannotationdemo.Entity.User;
import com.example.springannotationdemo.Service.EmployeeService;
import jakarta.annotation.PostConstruct;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")

@Scope("prototype")
public class EmployerController {
    @Autowired
    User user;  //field injection

    @Autowired
    Employee employee;


    @Autowired
    EmployeeService employeeService;

    public EmployerController() {
        System.out.println("Employer controller Init");
    }

    @GetMapping(path = "/employer")
    public String getEmployer() {

        return employeeService.getEmployee();
    }

    @GetMapping(path = "/employerById")
    public String getEmployerId(@RequestParam(name = "empId") Integer empId) {
        return "Employer id";
    }

    @GetMapping(path = "/employerByIdByPathId/{empId}")
    public String getEmployerByPathID(@PathVariable Integer empId) {
        return "Employer id";
    }

    @PostMapping("/addEmployee")
    public String addEmployee(@RequestBody Employee employee) {
        return "Employee added";
    }


    @PutMapping(path = "/updateEmployee")
    public String updateEmployee(Employee employee) {
        return "Employee updated";
    }

    @DeleteMapping(path = "/deleteeEmployee")
    public String deleteEmployee(Employee employee) {
        return "Employee deleted";
    }

    @PostConstruct
    public void init() {
        System.out.println("Employee Controller Hashcode : " + this.hashCode() +
                "User Object Hashcode : " + user.hashCode() +
                "Employee Object Hashcode : " + employee.hashCode());
    }

    @GetMapping(path = "/fetchuser1")
    public ResponseEntity<String> getUserDetails() {
        System.out.println("Fetch user api");
        return ResponseEntity.status(HttpStatus.OK).body("OK");
    }

    //session
    @GetMapping(path = "/logout")
    public ResponseEntity<String> logout(HttpServletRequest request) {
        System.out.println("Fetch user api");
        request.getSession().invalidate(); //destroy the session
        return ResponseEntity.status(HttpStatus.OK).body("OK");
    }


}

