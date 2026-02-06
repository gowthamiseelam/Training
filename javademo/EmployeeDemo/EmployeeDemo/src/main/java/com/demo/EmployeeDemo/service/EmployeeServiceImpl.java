package com.demo.EmployeeDemo.service;

import com.demo.EmployeeDemo.beans.Employee;
import com.demo.EmployeeDemo.dto.EmployeeRequest;
import com.demo.EmployeeDemo.dto.EmployeeResponse;
import com.demo.EmployeeDemo.exception.EmployeeNotFound;
import com.demo.EmployeeDemo.mapper.EmployeeMapper;
import com.demo.EmployeeDemo.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }
    @Override
    public List<EmployeeResponse> getAllEmployees() {
        List<EmployeeResponse> emp=EmployeeMapper.convertBeanToResponse(employeeRepository.findAll());
        return emp;
    }

    @Override
    public EmployeeResponse getEmployeeById(int empid) {
        Optional<EmployeeResponse> ob = EmployeeMapper.convertBeanToResponse(employeeRepository.findById(empid));
        return ob.orElseThrow(()->new EmployeeNotFound("Employee not found with id: " + empid));
    }

    @Override
    public void addEmployee(EmployeeRequest employee) {


    }

}
