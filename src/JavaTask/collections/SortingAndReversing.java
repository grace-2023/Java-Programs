package JavaTask.collections;

import java.util.Collections;
import java.util.LinkedList;

public class SortingAndReversing {
    public static void main(String[] args) {
        LinkedList<String> cities=new LinkedList<>();

        cities.add("Chennai");
        cities.add("Karur");
        cities.add("Hosur");
        cities.add("Bangalore");
        cities.add("Sivakasi");
        cities.add("Kochi");

        Collections.sort(cities);
        System.out.println("After sorting . Displayed in ascending order : " +cities);

        Collections.sort(cities,Collections.reverseOrder());
        System.out.println("Print in descending order : " +cities);

       Collections.reverse(cities);
        System.out.println("Using reverse method : " +cities);



    }
}
