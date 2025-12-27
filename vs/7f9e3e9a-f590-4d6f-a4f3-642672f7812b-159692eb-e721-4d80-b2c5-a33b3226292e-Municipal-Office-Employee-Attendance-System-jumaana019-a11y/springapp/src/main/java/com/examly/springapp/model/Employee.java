package com.examly.springapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private Long employeeId;

//     private String employeeCode;
//     private String employeeName;
//     private String department;

//     public Employee(Long employeeId,String employeeCode,String employeeName,String department)
//     {
//         this.employeeId=employeeId;
//         this.employeeCode=employeeCode;
//         this.employeeName=employeeName;
//         this.department=department;
//     }

//     public Long getEmployeeId()
//     {
//         return employeeId;
//     }
//     public void setEmployeeId(Long employeeId)
//     {
//         this.employeeId=employeeId;
//     }
//     public String getEmployeeCode()
//     {
//         return employeeCode;
//     }
//     public void setEmployeeCode(String employeeCode)
//     {
//         this.employeeCode=employeeCode;
//     }
//     public String getEmployeeName()
//     {
//         return employeeName;
//     }
//     public void setEmployeeName(String employeeName)
//     {
//         this.employeeName=employeeName;
//     }
//     public String getDepartment()
//     {
//         return department;
//     }
//     public void setDepartment(String department)
//     {
//         this.department=department;
//     }
       private Long id;
       private String empCode;
       private String name;
       private String email;
       private String department;
       public Long getId() {
           return id;
       }
       public void setId(Long id) {
           this.id = id;
       }
       public String getEmpCode() {
           return empCode;
       }
       public void setEmpCode(String empCode) {
           this.empCode = empCode;
       }
       public String getName() {
           return name;
       }
       public void setName(String name) {
           this.name = name;
       }
       public String getEmail() {
           return email;
       }
       public void setEmail(String email) {
           this.email = email;
       }
       public String getDepartment() {
           return department;
       }
       public void setDepartment(String department) {
           this.department = department;
       }
       
}
