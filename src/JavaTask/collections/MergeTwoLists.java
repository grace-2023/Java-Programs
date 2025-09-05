package JavaTask.collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class MergeTwoLists {

    public static void main(String[] args) {
        ArrayList<Integer> firstList=new ArrayList<>(Arrays.asList(1,3,5,7));

        ArrayList<Integer> secondList=new ArrayList<>(Arrays.asList(2,4,6,8));
        secondList.addAll(firstList);

        Collections.sort(secondList);
        System.out.println("Sort the merged list : " +secondList);

secondList.removeIf(n->n%2==0);
        System.out.println("After removing the even numbers : " +secondList);







    }
}
