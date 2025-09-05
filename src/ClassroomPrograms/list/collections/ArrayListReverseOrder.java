package ClassroomPrograms.list.collections;

import java.util.ArrayList;
import java.util.Collections;

public class ArrayListReverseOrder {
    public static void main(String[] args) {
        ArrayList<String> cars=new ArrayList<>();
        cars.add("Bentley");
        cars.add("Audi");
        cars.add("jaguar");

        Collections.sort(cars,Collections.reverseOrder());
for (String car:cars)
{
    System.out.println(car);
}

    }
}
