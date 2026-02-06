package com.demo.config;

import com.demo.beans.Address;
import com.demo.beans.MyUser;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@ComponentScan(basePackages = "com.demo")
@PropertySource("classpath:application.properties")
public class AppConfig {
    @Bean
    public Address getAddress(@Value("${address.street}") String street,@Value("${address.city}") String city, @Value("${address.state}") String state, @Value("${address.zipcode}") String zipcode){
        System.out.println("in Bean ");
        return new Address(street,city,state,zipcode);

    }

    @Bean
    public MyUser getUser(@Value("${user.uid}") int uid,@Value("${user.uname}") String uname,Address address){

        return new MyUser(uid,uname,address);

    }

}
