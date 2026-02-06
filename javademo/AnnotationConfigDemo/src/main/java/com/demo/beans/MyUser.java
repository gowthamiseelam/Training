package com.demo.beans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

//@Component
public class MyUser {
    private int uid;
    private String uname;
    private Address address;

    public MyUser() {
    }

    public MyUser( int uid,  String uname, Address address) {
        this.uid = uid;
        this.uname = uname;
        this.address = address;
    }

    public int getUid() {
        return uid;
    }
    //@Value("${user.uid: 1001}")
    public void setUid(int uid) {
        this.uid = uid;
    }

    public String getUname() {
        return uname;
    }
    //@Value("${user.uname}")
    public void setUname(String uname) {
        this.uname = uname;
    }

    public Address getAddress() {
        return address;
    }
    //@Autowired //3 types by name ,by Type and constructor and for both last only one bean should be of thet type
    public void setAddress(Address address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return "MyUser{" +
                "uid=" + uid +
                ", uname='" + uname + '\'' +
                ", address=" + address +
                '}';
    }
}
