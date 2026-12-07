package com.example.springannotationdemo.Service;
/*Business logic*/

import com.example.springannotationdemo.Repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

    @Autowired
     EmployeeRepository employeeRepository;

    public String getEmployee() {
        return  employeeRepository.getEmployeeName();
    }
}
