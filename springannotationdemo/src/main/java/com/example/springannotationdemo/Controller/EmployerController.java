package com.example.springannotationdemo.Controller;

import com.example.springannotationdemo.Entity.Employee;
import com.example.springannotationdemo.Service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@RestController
public class EmployerController {

    @Autowired
    EmployeeService employeeService;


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


    @PutMapping (path = "/updateEmployee")
    public String updateEmployee(Employee employee) {
        return "Employee updated";
    }

    @DeleteMapping(path = "/deleteeEmployee")
    public String deleteEmployee(Employee employee) {
        return "Employee deleted";
    }


}
