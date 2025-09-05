package ClassroomPrograms.string.concepts;

public class SplitStringToArray {

    public static void main(String[] args) {
        String str="apple,banana,orange";

        String fruits[]=str.split(",");
        for(String fruit:fruits)
        {
            System.out.println(fruit);
        }
        System.out.println();
        //using for loop
        System.out.println("Print the fruits : ");
        for(int i=0;i<fruits.length;i++)
        {

            System.out.println(fruits[i]);
        }
    }
}
