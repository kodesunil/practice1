package com.affixus.practice1.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.affixus.practice1.modal.Employee;

@RestController
@RequestMapping("/employee")
public class EmployeeController {
    

    @GetMapping("/e1")
    public Employee getEmployee1() {
        var employee = new Employee(); // No Args Contructor
        return employee;
    }


    @GetMapping("/e1A")
    public Employee getEmployee11() {
        var employee = new Employee(); // No Args Contructor
        employee.setId(1);
        employee.setName("sunil A");

        return employee;
    }


    @GetMapping("/e2")
    public Employee getEmployee2() {
        var employee = new Employee(1, "sunil", 30); // All Args Contructor
        return employee;
    }

    @GetMapping("/e2A")
    public Employee getEmployee2A() {
        var employee = new Employee(1, "sunil", 0); // All Args Contructor
        employee.setAge(21);
        return employee;
    }



    @GetMapping("/e3")
    public Employee getEmployee3() {
        var employee = Employee.builder()
            .id(11)
            .name("sunil")
            .age(30)
            .build();
        return employee;
    }

}
