package JavaTask.collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SearchingAndChecking {

    public static void main(String[] args) {

        List<Integer> numbers=new ArrayList<Integer>(Arrays.asList(10,20,30,40,50));

        //Find the index of 40.
        numbers.indexOf(40);
        System.out.println("Find the index of 40 : " +numbers);

        //Check if 30 exists in the list.
        System.out.println("Check if 30 exists in the list ? : " +numbers.contains(30));

        //Replace 20 with 25.
        System.out.println("Replace 20 with 25 : " +numbers.set(1 , 25));

        //Remove 50 from the list and print the updated list.
        numbers.remove("50");
        System.out.println("Remove 50 from the list and print the updated list : " +numbers);

    }
}
