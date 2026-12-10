package com.chisumo.SpringBootApplicationDemo.Repository;


import com.chisumo.SpringBootApplicationDemo.Entity.Employee;
import org.springframework.stereotype.Repository;

@Repository
public class EmployeeRepository  {

    public  Employee getEmployee(Integer id){
        //db Operation, fetch the details for DB

        return new Employee(1 , "Chisumo", "IT", 24);
        //return "Chisumo";
    }
}
