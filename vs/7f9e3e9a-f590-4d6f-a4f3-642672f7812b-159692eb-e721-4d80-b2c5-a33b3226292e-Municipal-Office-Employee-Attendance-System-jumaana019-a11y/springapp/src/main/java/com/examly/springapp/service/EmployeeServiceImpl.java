package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Employee;
import com.examly.springapp.repository.EmployeeRepository;

@Service
public class EmployeeServiceImpl implements EmployeeService {
    
    @Autowired
    private EmployeeRepository employeeRepository;

    public Employee addEmployee(Employee employee){
        return employeeRepository.save(employee);
    }

    public Employee getEmployeeId(Long id){
        return employeeRepository.findById(id).orElse(null);
    }

    public Employee updateEmployee(Long id,Employee updated){
        Employee emp=employeeRepository.findById(id).orElse(null);
        if(emp!=null){
            emp.setEmpCode(updated.getEmpCode());
            emp.setName(updated.getName());
            emp.setEmail(updated.getEmail());
            emp.setDepartment(updated.getDepartment());
            return employeeRepository.save(emp);
        }
        return null;
    }

    public List<Employee>getAllEmployees(){
        return employeeRepository.findAll();
    }
    
}
