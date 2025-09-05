package ClassroomPrograms.controlstatements;

import java.util.Scanner;

public class FindAverage {

    public static void main(String[] args) {
        int firstNumber,secondNumber , thirdNumber ;

        Scanner s=new Scanner(System.in);
        System.out.println("Enter all the three numbers");
       firstNumber= s.nextInt();
       secondNumber=s.nextInt();
       thirdNumber=s.nextInt();

       double average=(firstNumber+secondNumber+thirdNumber)/3;
        System.out.println("Average of the given numbers " +average);
    }
}
