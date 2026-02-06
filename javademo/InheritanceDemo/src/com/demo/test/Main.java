package com.demo.test;

import com.demo.beans.Employee;
import com.demo.beans.SalariedEmp;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Employee e1 = new Employee(12,"Gowthami","628198827","HR","manager");
        System.out.println(e1);
        SalariedEmp se1=new SalariedEmp(13,"Nikhila","234567","HR","manager",12000);



    }
}