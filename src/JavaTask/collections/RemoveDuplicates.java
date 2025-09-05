package JavaTask.collections;

import java.util.ArrayList;

public class RemoveDuplicates {
    public static void main(String[] args) {

        ArrayList<String> names=new ArrayList<>();
        names.add("Apple");
        names.add("orange");
        names.add("Apple");
        names.add("grapes");
        names.add("orange");

        System.out.println("Print before removing duplicates : ");
        System.out.println(names);

        ArrayList<String> uniqueNames=new ArrayList<>();

        System.out.println("Print after removing duplicates : ");
        for(String name:names)
        {
            if(!uniqueNames.contains(name)){
                uniqueNames.add(name);
            }
        }

        System.out.println(uniqueNames);

    }
}
