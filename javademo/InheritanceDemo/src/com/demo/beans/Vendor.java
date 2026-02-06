package com.demo.beans;

public class Vendor extends Employee{
    private int no_of_emp;
    private double charges;

    public Vendor(int pid, String pname, String mobile, String dept, String desg) {
        super(pid, pname, mobile, dept, desg);
        no_of_emp=0;
        charges=0;
    }

    public Vendor(int pid, String pname, String mobile, String dept, String desg, int no_of_emp, double charges) {
        super(pid, pname, mobile, dept, desg);
        this.no_of_emp = no_of_emp;
        this.charges = charges;
    }

    public int getNo_of_emp() {
        return no_of_emp;
    }

    public void setNo_of_emp(int no_of_emp) {
        this.no_of_emp = no_of_emp;
    }

    public double getCharges() {
        return charges;
    }

    public void setCharges(double charges) {
        this.charges = charges;
    }

    @Override
    public String toString() {
        return super.toString()+"Vendor{" +
                "no_of_emp=" + no_of_emp +
                ", charges=" + charges +
                '}';
    }

    @Override
    public double calculateSal() {
        return no_of_emp*charges;
    }
}
