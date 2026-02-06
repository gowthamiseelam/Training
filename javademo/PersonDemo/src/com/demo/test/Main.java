package com.demo.test;

import com.demo.beans.Person;

import java.time.LocalDate;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
       Person p1=new Person("Gowthami","Hyderabad",LocalDate.of(2004,9,17));
       System.out.println(p1);
       Person p2=new Person("Nikhila","Hyderabad",LocalDate.of(2007,6,27));
        System.out.println(p2);
    }
}