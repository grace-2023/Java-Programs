package com.java.practice;

import java.util.Scanner;

public class PalindromeVerify {
    public static void main(String[] args) {
        System.out.println("Enter a string : ");
        Scanner sc=new Scanner(System.in);
       String str= sc.nextLine();

      str= str.toLowerCase();

      String reverse="";
      for (int i=str.length()-1;i>=0;i--)
      {
          reverse=str.charAt(i)+reverse;
      }
        System.out.println(reverse);

      if ((str.equals(reverse)))
      {
          System.out.println(str +" is a palindrome");
      }else {
          System.out.println(str+ " is not a palindrome");
      }



    }
}
