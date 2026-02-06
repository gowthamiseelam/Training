package com.demo.config;

import com.demo.beans.Address;
import com.demo.beans.Player;
import com.demo.beans.Team;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@ComponentScan(basePackages = "com.demo")
@PropertySource("classpath:application.properties")

public class AppConfig {
    @Bean("address")
    public Address getAddress(@Value("${address.street}") String street,@Value("${address.city}") String city, @Value("${address.state}") String state, @Value("${address.zipcode}") String zipcode){
        System.out.println("in Bean ");
        return new Address(street,city,state,zipcode);

    }
    @Bean("team")
    public Team getTeam(@Value("${team.tid}") int tid,@Value("${team.tname}") String tname,@Value("${team.no_of_players}") int no_of_players, Player coach){
        System.out.println("in Bean ");
        return new Team(tid,tname,no_of_players,coach);
    }
    @Bean("player")
    public Player getPlayer(@Value("${player.pid}") int pid,@Value("${player.pname}") String pname,@Value("${player.specialization}") String specialization, Address address){
        System.out.println("in Bean ");
        return new Player(pid,pname,specialization,address);
    }


}
