package JavaTask.Arrays;

public class SumOfArray {

    public static void main(String[] args) {
        int[] arrayOfNumbers={10,20,30,40,50};
        int sum=0;

        for (int i=0;i<arrayOfNumbers.length;i++)
        {

            sum=arrayOfNumbers[i]+sum;

        }

        System.out.println("Sum of array elements : " +sum);

    }
}
