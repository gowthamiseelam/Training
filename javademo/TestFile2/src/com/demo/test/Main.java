package com.demo.test;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import com.demo.service.NumberService;

import java.util.Scanner;
//import com.demo.service.NumberService;

public class Main {
    public static void main(String[] args) {

        Scanner s=new Scanner(System.in);
        int choice=0;
        do{
            System.out.println("1.Factorial \n 2.PrintTable \n 3.Prime \n 4.Exit \n");
            System.out.println("Enter Choice: ");
            choice =s.nextInt();
            switch(choice){
                case 1 -> {
                    System.out.println("Enter a Number: ");
                    int n=s.nextInt();
                    int ans= NumberService.factorial(n);
                    System.out.println("Factorial: "+ans);
                }

                case 2 -> {
                    System.out.println("Enter a Number: ");
                    int n=s.nextInt();
                    NumberService.mul(n);

                }
                case 3 -> {
                    System.out.println("Enter a Number: ");
                    int n=s.nextInt();
                    boolean ans= NumberService.prime(n);
                    if (ans) {
                        System.out.println(n + " is a prime number");
                    }
                    else {
                        System.out.println(n + " is a prime number");
                    }

                }

                case 4 -> {
                    System.out.println("Thank you for visiting !!");
                    //System.exit(0) 0-> status success or not
                }
                default -> {
                    System.out.println("Wrong choice!!");
                }
            }
        }while(choice!=4);


    }
}