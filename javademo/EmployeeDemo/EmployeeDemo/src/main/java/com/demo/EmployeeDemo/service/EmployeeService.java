package com.demo.EmployeeDemo.service;

import com.demo.EmployeeDemo.beans.Employee;
import com.demo.EmployeeDemo.dto.EmployeeRequest;
import com.demo.EmployeeDemo.dto.EmployeeResponse;

import java.util.List;

public interface EmployeeService {
    List<EmployeeResponse> getAllEmployees();

    EmployeeResponse getEmployeeById(int id);

    void addEmployee(EmployeeRequest employee);
}
