package JavaTask.collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;

public class ConversionList {

    public static void main(String[] args) {
        ArrayList<String> arraylist=new ArrayList<>(Arrays.asList("Orange","Grapes","Apple","Pomo","lemon"));
        System.out.println("Print arraylist : " +arraylist);

        LinkedList<String> linkedlist=new LinkedList<>(arraylist);
        System.out.println("Print Linked list : " +linkedlist);

        linkedlist.add("Peaches");
        System.out.println("Print arraylist after adding new fruit in the LinkedList : " +arraylist);
        System.out.println("Print linkedlist after adding new fruit in the LinkedList : " +linkedlist);
    }
}
