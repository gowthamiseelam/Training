package com.demo.beans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

//@Component
public class Player {
    private int pid;
    private String pname;
    private String specialization;
    private Address address;

    public Player() {
    }

    public Player(int pid, String pname, String specialization, Address address) {
        this.pid = pid;
        this.pname = pname;
        this.specialization = specialization;
        this.address = address;
    }

    public int getPid() {
        return pid;
    }
    //@Value("${player.pid}")
    public void setPid(int pid) {
        this.pid = pid;
    }

    public String getPname() {
        return pname;
    }
    //@Value("${player.pname}")
    public void setPname(String pname) {
        this.pname = pname;
    }

    public String getSpecialization() {
        return specialization;
    }
    //@Value("${player.specialization}")
    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public Address getAddress() {
        return address;
    }
    //@Autowired
    public void setAddress(Address address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return "Player{" +
                "pid=" + pid +
                ", pname='" + pname + '\'' +
                ", specialization='" + specialization + '\'' +
                ", address=" + address +
                '}';
    }
}
