package com.demo.beans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

//@Component
public class Address {

    private String street;
    private String city;
    private String state;
    private String zipcode;

    public Address() {
        super();
        System.out.println("in default constructor");
    }

    public Address(String street, String city, String state, String zipcode) {
        System.out.println("in parameterized constructor");
        this.street = street;
        this.city = city;
        this.state = state;
        this.zipcode = zipcode;
    }

    public String getStreet() {
        return street;
    }
    //@Value("Adarsh Nagar")
    public void setStreet(String street) {
        System.out.println("in Street setter");
        this.street = street;
    }

    public String getCity() {
        return city;
    }
    //@Value("Pune")
    public void setCity(String city) {
        System.out.println("in city setter");
        this.city = city;
    }

    public String getState() {
        return state;
    }
    //@Value("${address.state}")
    public void setState(String state) {
        System.out.println("in State setter");
        this.state = state;
    }

    public String getZipcode() {
        return zipcode;
    }
    //@Value("${address.zipcode: 501301}")
    //after colon what mentioned is default if it is not fount in properties file it will be printed
    public void setZipcode(String zipcode) {
        System.out.println("in zipcode setter");
        this.zipcode = zipcode;
    }

    @Override
    public String toString() {
        return "Address{" +
                "street='" + street + '\'' +
                ", city='" + city + '\'' +
                ", state='" + state + '\'' +
                ", zipcode='" + zipcode + '\'' +
                '}';
    }
}
