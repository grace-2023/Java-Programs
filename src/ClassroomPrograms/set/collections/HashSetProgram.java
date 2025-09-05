package ClassroomPrograms.set.collections;
import java.util.HashSet;

public class HashSetProgram {

    public static void main(String[] args) {
        HashSet<String> fruits = new HashSet<>();
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Orange");
        fruits.add("Orange");

        System.out.println(fruits);
        System.out.println("Does the list contains mango ? : " +fruits.contains("mango"));
        fruits.remove("Apple");

        for (String fruit:fruits)
        {
            System.out.println(fruit);
        }

    }
}
