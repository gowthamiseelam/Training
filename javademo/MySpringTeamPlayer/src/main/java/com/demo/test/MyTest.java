package com.demo.test;

import com.demo.beans.Address;
import com.demo.beans.Player;
import com.demo.beans.Team;
import com.demo.config.AppConfig;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MyTest {
    public static void main(String[] args){


        ApplicationContext ctx=new AnnotationConfigApplicationContext(AppConfig.class);
        Team t1=(Team) ctx.getBean("team");
        System.out.println("in main "+t1);

        Player p1=(Player) ctx.getBean("player");
        System.out.println("in main "+p1);

        Address a1=(Address) ctx.getBean("address");
        System.out.println("in main "+a1);
        


    }
}
