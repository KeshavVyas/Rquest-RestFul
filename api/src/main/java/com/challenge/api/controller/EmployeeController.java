package com.challenge.api.controller;

import com.challenge.api.dto.CreateEmployeeRequest;
import com.challenge.api.model.Employee;
import com.challenge.api.model.EmployeeImpl;
import com.challenge.api.service.EmployeeService;
import java.util.List;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/employee")
public class EmployeeController {

    @Autowired
    private EmployeeService employee_service;

    @GetMapping
    public List<Employee> getAllEmployees() {
        return employee_service.getAllEmployees();
    }

    @GetMapping("/{uuid}")
    public Employee getEmployeeByUuid(@PathVariable UUID uuid) {
        return employee_service.getEmployeeByUuid(uuid);
    }

    @PostMapping
    public Employee createEmployee(@RequestBody CreateEmployeeRequest request) {
        // last name is not required for example purposes
        if (request.getFirst_name() == null || request.getFirst_name().trim().isEmpty()) {
            throw new IllegalArgumentException("First name is required");
        }
        if (request.getSalary() == null) {
            throw new IllegalArgumentException("Salary is required");
        }
        if (request.getAge() == null) {
            throw new IllegalArgumentException("Age is required");
        }
        if (request.getJob_title() == null || request.getJob_title().trim().isEmpty()) {
            throw new IllegalArgumentException("Job title is required");
        }
        if (request.getEmail() == null || request.getEmail().trim().isEmpty()) {
            throw new IllegalArgumentException("Email is required");
        }
        
        EmployeeImpl new_employee = new EmployeeImpl(
                request.getFirst_name(),
                request.getLast_name(),
                request.getSalary(),
                request.getAge(),
                request.getJob_title(),
                request.getEmail());
        return employee_service.createEmployee(new_employee);
    }
}
