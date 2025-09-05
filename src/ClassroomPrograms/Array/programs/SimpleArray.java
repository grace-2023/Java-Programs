package ClassroomPrograms.Array.programs;

import java.util.Arrays;

public class SimpleArray {



    public static void main(String[] args) {
        int[] numbers={1,28,40,5};
        Arrays.sort(numbers);
        System.out.println(Arrays.toString(numbers));

  /*     int[] numbers1= Arrays.copyOf(numbers,3);
        for(int i=0;i< numbers.length;i++)
          System.out.println("Print the Arrays : " +numbers[i]);

        System.out.println("Copy to Array : " +numbers1[i]);*/
numbers[1]=0;
        System.out.println("Length of array : " +numbers.length);
        for(int num:numbers)
        {
            System.out.println("Print array using for each: " +num) ;

        }
    }

}
