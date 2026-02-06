package com.demo.EmployeeDemo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class EmployeeResponse {
    private int empid;
    private String name;
    private double sal;
    private double bonus;
    private double netsal;



}
