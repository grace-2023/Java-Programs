package JavaTask.collections;

import java.util.LinkedList;

public class LinkedListTask {
    public static void main(String[] args) {
        LinkedList<String> task =new LinkedList<>();


        //1.Add 5 task
        task.add("Test case");
        task.add("Test development");
        task.add("Test strategy");
        task.add("Test plan");
        task.add("Test execution");
        System.out.println("Task " +task);
        //2.Insert a new task at the beginning and at the end.


        task.addFirst("Requirement");
        System.out.println("Insert a new task at the beginning : " +task);


        task.addLast("Test Closure");
        System.out.println("Insert a new task at the end : " +task);


        task.getFirst();
        System.out.println("Retrieve (but don’t remove) the first task : " +task);


        task.set(1,"Test analysis");
        System.out.println("Change the second task to Updated Task : " +task);


        task.removeLast();
        System.out.println("Remove the last task. : " +task);

        System.out.println("Print all the task : " +task);
     }
}
