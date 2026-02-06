package com.demo.EmployeeDemo.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeRequest {
    private int empid;
    private String name;
    private double sal;



    @Override
    public String toString() {
        return "EmployeeRequest{" +
                "empid=" + empid +
                ", name='" + name + '\'' +
                ", sal=" + sal +
                '}';
    }

}
