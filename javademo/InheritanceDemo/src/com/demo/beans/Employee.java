package com.demo.beans;

abstract public class Employee extends Person{
    private String dept;
    private String desg;


    public Employee(int pid, String pname, String mobile) {
        super(pid, pname, mobile);
        dept=null;
        desg=null;
    }

    public Employee(int pid, String pname, String mobile, String dept, String desg) {
        super(pid,pname,mobile);//to call parameterized constructor of parent ->person
        System.out.println("In Parameterized constructor");
        this.dept = dept;
        this.desg = desg;
        //calls parents default constructor by default
    }

    public String getDept() {
        return dept;
    }

    public void setDept(String dept) {
        this.dept = dept;
    }

    public String getDesg() {
        return desg;
    }

    public void setDesg(String desg) {
        this.desg = desg;
    }

    @Override
    public String toString() {
        return super.toString()+"Employee{" +
                "dept='" + dept + '\'' +
                ", desg='" + desg + '\'' +
                '}';
    }
    abstract public double calculateSal(){}
}
