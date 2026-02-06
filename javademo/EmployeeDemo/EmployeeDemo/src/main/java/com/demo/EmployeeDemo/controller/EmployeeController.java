package com.demo.EmployeeDemo.controller;


import com.demo.EmployeeDemo.beans.Employee;
import com.demo.EmployeeDemo.dto.EmployeeResponse;
import com.demo.EmployeeDemo.service.EmployeeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employee")
public class EmployeeController {
    private final EmployeeService employeeService;
    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }
    @GetMapping("/getemp")
    public ResponseEntity<List<EmployeeResponse>> getEmployees() {
        return ResponseEntity.ok(employeeService.getAllEmployees());
    }

    @GetMapping("/getemp/{id}")
    public ResponseEntity<EmployeeResponse> getEmployeeById(@PathVariable int id) {
        Employee employee = employeeService.getEmployeeById(id);
        return ResponseEntity.ok(employee);
    }
//
//    @PostMapping("/postemp")
//    public ResponseEntity<String> createEmployee(@RequestBody EmployeeRequest employee) {
//        // Implementation for creating an employee would go here
//        employeeService.addEmployee(employee);
//        return ResponseEntity.status(201).body("Employee created successfully");
//
//    }




}
