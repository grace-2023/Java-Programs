package ClassroomPrograms.list.collections;

import java.util.ArrayList;

public class ArrayListIterationMethod {
    public static void main(String[] args) {

        ArrayList<String> cars=new ArrayList<>();
        cars.add("BMW");
        cars.add("Bentley");

        int sizeOfCars=cars.size();
        System.out.println("sizeOfCars : " +sizeOfCars);

        for (int i=0;i<cars.size();i++) //size is 2
        {
            System.out.println(cars.get(i));
        }

        for (String car:cars)
        {
            System.out.println(car);
        }

    }
}
