package com.demo.beans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

//@Component
public class Team {
    private int tid;
    private String tname;
    private int no_of_players;
    private Player coach;

    public Team() {
    }
    public Team(int tid, String tname, int no_of_players, Player coach) {
        this.tid = tid;
        this.tname = tname;
        this.no_of_players = no_of_players;
        this.coach = coach;
    }

    public int getTid() {
        return tid;
    }
    //@Value("${team.tid}")
    public void setTid(int tid) {
        this.tid = tid;
    }

    public String getTname() {
        return tname;
    }
    //@Value("${team.tname}")
    public void setTname(String tname) {
        this.tname = tname;
    }

    public int getNo_of_players() {
        return no_of_players;
    }
    //@Value("${team.no_of_players}")
    public void setNo_of_players(int no_of_players) {
        this.no_of_players = no_of_players;
    }

    public Player getCoach() {
        return coach;
    }
    //@Autowired
    public void setCoach(Player coach) {
        this.coach = coach;
    }

    @Override
    public String toString() {
        return "Team{" +
                "tid=" + tid +
                ", tname='" + tname + '\'' +
                ", no_of_players=" + no_of_players +
                ", coach=" + coach +
                '}';
    }
}
