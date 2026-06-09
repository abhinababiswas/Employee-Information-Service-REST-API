package com.example.employee.controller;

import com.example.employee.model.Employee;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/employee")
public class RestAPIService {
    Employee emp;

    @GetMapping("{employeeID}")
    public Employee getEmployeeDetails(String employeeID){

        return emp;
//                new Employee("E1","Abhinaba Biswas",
//                "Kolkata","9087654321");
    }

    @PostMapping
    public String createEmployeeDetails(@RequestBody Employee emp){
        this.emp=emp;
        return "Employee created successfully!";
    }

    @PutMapping
    public String updateEmployeeDetails(@RequestBody Employee emp){
        this.emp=emp;
        return "Employee updated successfully!";
    }

    @DeleteMapping("{employeeID}")
    public String deleteEmployeeDetails(String employeeID){
        this.emp=null;
        return "Employee deleted successfully!";
    }
}
