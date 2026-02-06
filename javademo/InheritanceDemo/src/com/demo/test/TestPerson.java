package com.demo.test;

import java.util.Scanner;

public class TestPerson {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int choice=0;
        do {
            System.out.println("1.Add new Employee\n2.Delete Employee\n3.Update Employee\n4.Display all\n5.Display in sorted order\n6.Display by id\n7.Calculate Bonus\n8.Calculate Salary\n9.Exit\n");
            System.out.println("Enter Choice: ");
            choice=s.nextInt();
            switch(choice){
                case 1->{
                    System.out.println("1.Salaried");
                }
                case 2->{}
                case 3->{}
                case 4->{}
                case 5->{}
                case 6->{}
                case 7->{}
                case 8->{}
                case 9->{}
            }


        }while(choice!=9);
    }
}
