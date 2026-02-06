package com.demo.beans;

public class ContractEmp extends Employee{
    private double hrcharges;
    private double hrs;

    public ContractEmp(int pid, String pname, String mobile, String dept, String desg, double hrcharges, double hrs) {
        super(pid, pname, mobile, dept, desg);
        this.hrcharges = hrcharges;
        this.hrs = hrs;
    }

    public ContractEmp(int pid, String pname, String mobile, String dept, String desg) {
        super(pid, pname, mobile, dept, desg);
        hrcharges=0;
        hrs=0;
    }

    public double getHrcharges() {
        return hrcharges;
    }

    public void setHrcharges(double hrcharges) {
        this.hrcharges = hrcharges;
    }

    public double getHrs() {
        return hrs;
    }

    public void setHrs(double hrs) {
        this.hrs = hrs;
    }

    @Override
    public String toString() {
        return super.toString()+"ContractEmp{" +
                "hrcharges=" + hrcharges +
                ", hrs=" + hrs +
                '}';
    }

    @Override
    public double calculateSal() {
        return hrcharges*hrs;
    }
}
