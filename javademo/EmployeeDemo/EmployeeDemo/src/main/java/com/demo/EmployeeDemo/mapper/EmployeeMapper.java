package com.demo.EmployeeDemo.mapper;

import com.demo.EmployeeDemo.beans.Employee;
import com.demo.EmployeeDemo.dto.EmployeeResponse;

import java.util.List;
import java.util.Optional;

public class EmployeeMapper {

    public static List<EmployeeResponse> convertBeanToRespons(Employee all) {
        List<EmployeeResponse> responseList = new java.util.ArrayList<>();
        for (Employee emp : all) {
            EmployeeResponse response = new EmployeeResponse();
            response.setEmpid(emp.getEmpid());
            response.setName(emp.getName());
            response.setSal(emp.getSal());
            response.setBonus(emp.getBonus());
            double netsal=emp.getSal()+emp.getBonus()+emp.getSal()* 0.33;
            response.setNetsal(netsal);

            responseList.add(response);

        }
        return responseList;
    }
}
