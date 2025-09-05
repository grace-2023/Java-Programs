package com.java.practice;

public class Fibonacci {
    public static void main(String[] args) {
        int num1=0,num2=1;
        int num=10;
        System.out.println("Fibonacci series " +num1+ " "+num2);

        for (int i=2;i<num;i++)
        {
            int num3=num1+num2;
            System.out.println(num3);
            num1=num2;
            num2=num3;
        }
    }
}
