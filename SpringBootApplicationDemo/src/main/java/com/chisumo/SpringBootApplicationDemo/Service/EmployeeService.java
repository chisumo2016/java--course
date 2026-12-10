package com.chisumo.SpringBootApplicationDemo.Service;

import com.chisumo.SpringBootApplicationDemo.Dto.EmployeeDTO;
import com.chisumo.SpringBootApplicationDemo.Entity.Employee;
import com.chisumo.SpringBootApplicationDemo.Repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

    @Autowired
    EmployeeRepository employeeRepository ;

    public EmployeeDTO getEmployee(Integer id) {
        Employee employee = employeeRepository.getEmployee(id);
        EmployeeDTO employeeDTO = new EmployeeDTO();

        return employeeDTO.EmployeeMapper(employee); //return to your controller

        //return employee;
    }
}
