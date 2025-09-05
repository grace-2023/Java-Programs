package ClassroomPrograms.list.collections;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class ListDemo {
    public static void main(String[] args) {
        List<String> arraylist=new ArrayList<String>();
        List<Character> arralist1 =new ArrayList<Character>();
        List<Integer> arralist2 =new ArrayList<Integer>();

        //List maintains the order

        arraylist.add("Apple");
        arraylist.add("Grapes");
        arraylist.add("Banana");
        arraylist.add("orange");
        arraylist.add("Grapes");   //duplicates are allowed
        arraylist.add(null);        //null value is allowed

        System.out.println("ArrayList : " +arraylist);
        System.out.println("Print first element in arraylist : " +arraylist.get(0));
        arraylist.set(1,"Mango");
        System.out.println("After replacing apple with mango " +arraylist);
        arraylist.remove("Apple");
        System.out.println("After removing apple " +arraylist);
        System.out.println("Contains mango ? " +arraylist.contains("mango")); //case sensitive

        LinkedList<Integer> linkedList=new LinkedList<Integer>();

    }
}
