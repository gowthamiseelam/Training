package com.demo.service;

public class NumberService {
    public static int factorial(int num){
        int f=1;
        for(int i=1;i<=num;i++){
            f*=f;
        }
        return f;
    }

    public static void mul(int n) {
        for (int i = 1; i <= 10; i++) {
            System.out.println(i + " x " + n + " = " + i * n);
        }
    }
    public static boolean prime(int n) {
        for (int i = 2; i < n; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;

    }
}
