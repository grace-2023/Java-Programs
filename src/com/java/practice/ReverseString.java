package com.java.practice;

public class ReverseString {
    public static void main(String[] args) {
        String courseName ="Automation";
 String reverse="";
 char ch;

        for(int i=0;i<courseName.length();i++)
        {
      ch=courseName.charAt(i);
      reverse=ch+reverse;
        }
        System.out.println(reverse);
    }
}
