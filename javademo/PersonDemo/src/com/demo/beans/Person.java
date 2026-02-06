package com.demo.beans;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Person {
    static int count;
    static{
        count=0;
    }
    private String pid;
    private String pname;
    private String address;
    private LocalDate bday;
    //default constructor
    public Person(){
        System.out.println("Default Constructor");
        pid=generateId("xxxx");
        pname=null;
        address=null;
        bday=null;
    }
    public Person(String pname,String address,LocalDate bday){
        System.out.println("Parameterized Constructor");
        this.pid=generateId(pname);
        this.pname=pname;
        this.address=address;
        this.bday=bday;
    }
    //public String toString(){
        //return "Id : "+this.pid+" Name : "+this.pname+" Address : "+this.address+" BirthDate : "+this.bday;
    //}
    private String generateId(String pname){
        String nm=pname.substring(0,2);
        count++;
        return nm+count;
    }

    public void setPname(String pname) {
        this.pname = pname;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setBday(LocalDate bday) {
        this.bday = bday;
    }

    public String getPname() {
        return pname;
    }

    public LocalDate getBday() {
        return bday;
    }

    public String getAddress() {
        return address;
    }

    public String getPid(){
        return this.pid;
    }

    @Override
    public String toString() {
        String str=null;
        if (bday!=null) {
            str = bday.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        }
        return "Person " +
                "pid=" + pid +
                ", pname='" + pname + '\'' +
                ", address='" + address + '\'' +
                ", bday=" + str;
    }
}
