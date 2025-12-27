package com.examly.springapp.service;

import java.util.List;

import com.examly.springapp.model.Employee;

public interface EmployeeService {
    Employee addEmployee(Employee employee);
    Employee getEmployeeId(Long id);
    Employee updateEmployee(Long id,Employee updated);
    List<Employee>getAllEmployees();
}
