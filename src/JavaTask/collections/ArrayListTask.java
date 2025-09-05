package JavaTask.collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

public class ArrayListTask {
    public static void main(String[] args) {

        ArrayList<String> students=new ArrayList<>();
        students.add("Grace");
        students.add("Miffy");
        students.add("Nancy");
        students.add("Nancy");
        students.add("lizy");
        System.out.println("List of students : " +students);

        //add 3 more students

        students.add("Gideon");
        students.add("lizy");
        students.add("Tharun");

        System.out.println("After adding 3 more students : " +students);

        //Replace the 3rd student name with "updatedname"

        students.set(2,"Immanuel");
        System.out.println("After replacing the 3rd student with immanuel: "  + students);

        //Remove the 2nd student

        students.remove(2);
        System.out.println("After removing the 2nd student : " +students);

        //Display the total no of students
        System.out.println("Display the total no of students " +students);

  //print all the students using loop

        for (int i=0;i<students.size();i++)
        {
         String indexOfStudents=  students.get(i);
        }
        System.out.println("Print all the students using for loop : " +students);

        //using for each loop

        System.out.println("Using for each loop : ");
        for (String totalStudents:students)
        {
            System.out.println(totalStudents);
        }

        //Using Iterator

        System.out.println("Using List Iterator : ");
        ListIterator<String> n=students.listIterator();

        System.out.println("Forward Iteration : ");
        while ((n.hasNext()))
        {
            System.out.println(n.next());
        }

        System.out.println("Backward Iteration : ");
  while (n.hasPrevious())
  {
      System.out.println(n.previous());
  }

        System.out.println("Using Iterator : ");
        Iterator<String> iterate=students.iterator();
        System.out.println("Using Forward iterator : ");
        while (iterate.hasNext())
        {
            System.out.println(iterate.next());
        }



    }
}
