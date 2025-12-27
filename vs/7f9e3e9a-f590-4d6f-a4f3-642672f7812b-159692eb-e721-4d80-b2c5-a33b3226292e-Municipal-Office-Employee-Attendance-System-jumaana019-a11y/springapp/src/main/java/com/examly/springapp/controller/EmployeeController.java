package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Employee;
import com.examly.springapp.repository.EmployeeRepository;
import com.examly.springapp.service.EmployeeService;

@RestController
@RequestMapping("/employees")
public class EmployeeController {
    // @RequestMapping("/{id}")
    // public String getEmployee(@PathVariable int id){
    //     return "Employee " + id;
    // }
    @Autowired
    private EmployeeService employeeService;

    @PostMapping
    public Employee addEmployee(@RequestBody Employee employee){
        return employeeService.addEmployee(employee);
    }
    @GetMapping("/{id}")
    public Employee getEmployeeId(@PathVariable Long id){
        return employeeService.getEmployeeId(id);
    }
    @PutMapping("/{id}")
    public Employee updateEmployee(@PathVariable Long id,@RequestBody Employee updated){
        Employee emp=employeeService.updateEmployee(id, updated);
        if(emp!=null)
        {
            return emp;
        }
        return null;
    }
    @GetMapping
    public List<Employee>getAllEmployees(){
        return employeeService.getAllEmployees();
    }
}
