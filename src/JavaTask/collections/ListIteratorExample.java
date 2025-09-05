package JavaTask.collections;

import java.util.*;

public class ListIteratorExample {
    public static void main(String[] args) {

        List<String> names=new ArrayList<>(Arrays.asList("Grace" , "Miffy" , "Nancy"));

        ListIterator<String> listiterate=names.listIterator();

        System.out.println("ForwardIteration");
        while (listiterate.hasNext())
        {
            System.out.println(listiterate.next());
        }
        System.out.println("Backward Iteration");
        while (listiterate.hasPrevious())
        {
            System.out.println(listiterate.previous());
        }

        Iterator<String> n=names.iterator();
        System.out.println("Using Iterator");
        while (n.hasNext())
        {
          String username=  n.next();
            System.out.println(username);
        }
    }
}
