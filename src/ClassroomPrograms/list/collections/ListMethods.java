package ClassroomPrograms.list.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class ListMethods {
    public static void main(String[] args) {
        List<String> list=new ArrayList<String>();

        // 1. add - adds the element at the bottom
        list.add("Mango");
        list.add("Grapes");
        list.add("Apple");
        list.add("Apple");
        System.out.println("Display the list : " +list);

        //2. add - adds in specific index

        list.add(1,"Cherry");
      System.out.println("After adding (index, element): " + list);

      //3.Get the list using the index
        System.out.println("Elements at the index 2 : " +list.get(2));

        // 4.set - replace the element (int index , e Element )
        list.set(0,"Grapes");
        System.out.println("After set" +list);

        //5.Remove using index
        list.remove(0);
        System.out.println("After remove using index : " +list);

        //6.Remove using objects - Removes the first occurence of the element

        list.remove("Apple");
        System.out.println("After remove using object : " +list);

        //7.contains object
        System.out.println("contains apple? " +list.contains("Apple"));

        //8.size
        System.out.println("List available now : " +list);
        System.out.println("Size of the list " +list.size());

        //9.IsEmpty()
        System.out.println("Is the list empty ? " +list.isEmpty());

        list.add("Apple");
        System.out.println("After adding apple" +list);

       // 10.First Index of Apple
        System.out.println("First Index of apple " +list.indexOf("Apple"));

        // 11.First Index of Apple
        System.out.println("Last Index of apple " +list.lastIndexOf("Apple") );


       // 12.sublist (int fromIndex , toIndex)
        System.out.println("Available list now : " +list);
        System.out.println("Sublist (0 to 3) " +list.subList(0,3));

     //   13.addAll(collections c)

        List<String> newFruits=new ArrayList<String>();
        newFruits.add("Pineapple");
        newFruits.add("Cherries");

        list.addAll(newFruits);
        System.out.println("After addAll method : " +list);

        //14.removeAll(Collection c) - Removes all the element in the given collection
                list.removeAll(Collections.singleton("Apple"));
        System.out.println("After removeAll(Apple) :" +list );
        //15.retainAll(Collection c) - Keeps only the element in the given collection

        list.retainAll(Collections.singleton("Pineapple"));
        System.out.println("After retainAll(Pineapple) :" +list );

      //  16.list.clear() - Removes all the element
        list.clear();
        System.out.println("After clear() " +list);
    }
}
