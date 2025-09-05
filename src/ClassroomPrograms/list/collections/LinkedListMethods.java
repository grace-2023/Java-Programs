package ClassroomPrograms.list.collections;

import sun.awt.image.ImageWatched;

import java.util.Collection;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

public class LinkedListMethods {
    public static void main(String[] args) {

        LinkedList<String> linkedList=new LinkedList<String>();

        // 1. add(E e) - Add element at end
        linkedList.add("Apple");
        linkedList.add("Banana");
        linkedList.add("Cherry");
        System.out.println("After add() :" +linkedList);

        //2.add(int index,E element) - Add at specific index
        linkedList.add(1,"Mango");
        System.out.println("After add(index,element" +linkedList);

        //3.get(int index)

        System.out.println("Element at index 2 : " +linkedList.get(2));

        //4.set(index ,element)-replace element
        linkedList.set(1,"Cherries");


        //5.remove(object)
        linkedList.remove("Cherry");
        System.out.println("After remove(Cherry) " +linkedList) ;

        //6.remove(index)
        linkedList.remove(1);
        System.out.println("After remove(index) " +linkedList);

        //7.contains(object)
        System.out.println("contains Apple? " +linkedList);

        //8.size()
        System.out.println("Size of linkedlist : " +linkedList.size());

        //9.isEmpty
        System.out.println("Is linkedlistEmpty " +linkedList.isEmpty());

        //10.First Index - indexOf

        System.out.println("First index of Apple : " +linkedList.indexOf("Apple"));

        //11.lastIndexof(object)
        linkedList.lastIndexOf("Apple");
        System.out.println("Last index of Apple : " +linkedList.lastIndexOf("Apple"));

        //12.sublist(fromIndex, toIndex)
        System.out.println("Sublist(0 tp 2) : " +linkedList.subList(0,2));

        //13.addAll(Collection c)
        List<String> newFruits = new LinkedList<String>();
        newFruits.add("Pineapple");
        newFruits.add("Orange");
        linkedList.addAll(newFruits);
        System.out.println("After addAll(): " + linkedList);


        //14.removeAll(Collection c)- remove the element given in the collection
        linkedList.removeAll(Collections.singleton("Apple"));
        System.out.println("After removeAll(Apple) : " +linkedList);

        //15.retainAll(Collection c)- keeps the element given in the collection
        linkedList.retainAll(Collections.singleton("Pineapple"));
        System.out.println("After retainAll(Pineapple) : " +linkedList );

        //16.clear() - removes all the elements
        linkedList.clear();
        System.out.println("After clear() : "+linkedList);

        //Linkedlist specific methods

        linkedList.add("A");
        linkedList.add("B");
        linkedList.add("C");

        System.out.println(" \n current list : " +linkedList);

        //17.addFirst(E)

        linkedList.addFirst("Start");
        System.out.println("After addFirst(start)" +linkedList );

        //18.addLast
        linkedList.addLast("End");
        System.out.println("After addLast(End)" +linkedList );

        //19.getFirst
        System.out.println("Get First : " +linkedList.getFirst());

        //20.getLast
        System.out.println("Get First : " +linkedList.getLast());

        //21.removeFirst
        linkedList.removeFirst();
        System.out.println("after removeFirst : " +linkedList);

        //22.removeLast
        linkedList.removeLast();
        System.out.println("after removeLast : " +linkedList);



    }
}
