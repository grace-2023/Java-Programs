package ClassroomPrograms.controlstatements;

import java.util.Scanner;

public class LargestOfThreeNumbers {
    public static void main(String[] args) {
    int a, b, c;
        Scanner scanner=new Scanner(System.in);
        System.out.println("Enter all the numbers : ");
a=scanner.nextInt();
        b=scanner.nextInt();
        c=scanner.nextInt();
        int largestnum=(a>b)?(a>c?a:c):(b>c?b:c);
        System.out.println("Largest number is " +largestnum);
    }
}
