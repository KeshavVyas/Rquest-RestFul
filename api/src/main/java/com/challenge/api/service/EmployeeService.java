package com.challenge.api.service;

import com.challenge.api.model.Employee;
import com.challenge.api.model.EmployeeImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.springframework.stereotype.Service;


@Service
public class EmployeeService {

    private List<Employee> employee_list = new ArrayList<>();
    private Map<UUID, Employee> employee_map = new HashMap<>();


    public EmployeeService() {
        EmployeeImpl employee1 = new EmployeeImpl("John", "Doe", 50000, 30, "Developer", "john.doe@company.com");
        employee1.setUuid(UUID.randomUUID());
        employee_list.add(employee1);
        employee_map.put(employee1.getUuid(), employee1);

        EmployeeImpl employee2 = new EmployeeImpl("Jane", "Smith", 60000, 25, "Manager", "jane.smith@company.com");
        employee2.setUuid(UUID.randomUUID());
        employee_list.add(employee2);
        employee_map.put(employee2.getUuid(), employee2);

        EmployeeImpl employee3 = new EmployeeImpl("Bob", "Johnson", 45000, 35, "Analyst", "bob.johnson@company.com");
        employee3.setUuid(UUID.randomUUID());
        employee_list.add(employee3);
        employee_map.put(employee3.getUuid(), employee3);
    }


    public List<Employee> getAllEmployees() {
        return employee_list;
    }


    public Employee getEmployeeByUuid(UUID uuid) {
        return employee_map.get(uuid);
    }


    public Employee createEmployee(Employee new_employee) {
        new_employee.setUuid(UUID.randomUUID());
        employee_list.add(new_employee);
        employee_map.put(new_employee.getUuid(), new_employee);
        return new_employee;
    }


}