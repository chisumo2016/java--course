package streams.terminalOperations;

import streams.Employee;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/*
     GroupBy - Group EMPLOYESS by Dept
 */

public class GroupingByDemo {

    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
                new Employee("Alice", "HR", 3000),
                new Employee("Bob" ,"IT", 4000),
                new Employee("Charlie", "HR", 3500),
                new Employee( "Dave", "IT", 45000),
                new Employee( "Eve", "Finance", 5000)
        );

        System.out.println("Group employee by department");

        //Group employee by department
        Map<String, List<Employee>> employeeByDepartment =
                employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment));

        //Print the grouped employees
        employeeByDepartment.forEach((department, employeesInDepartment) -> {
            System.out.println("Department: " + department);
            employeesInDepartment.forEach(System.out::println); //employee -> System.out.println(employee)
        });
    }
}
