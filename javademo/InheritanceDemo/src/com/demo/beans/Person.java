package com.demo.beans;

public class Person {
    private int pid;
    private String pname;
    private String mobile;


    public Person() {
        System.out.println("In Default constructor");
        pid=0;
        pname=null;
        mobile=null;
    }

    public Person(int pid, String pname, String mobile) {
        System.out.println("In Parameterized constructor");
        this.pid = pid;
        this.pname = pname;
        this.mobile = mobile;
    }

    public int getPid() {
        return pid;
    }

    public void setPid(int pid) {
        this.pid = pid;
    }

    public String getPname() {
        return pname;
    }

    public void setPname(String pname) {
        this.pname = pname;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    @Override
    public String toString() {
        return "Person{" +
                "pid=" + pid +
                ", pname='" + pname + '\'' +
                ", mobile='" + mobile + '\'' +
                '}';
    }
}
