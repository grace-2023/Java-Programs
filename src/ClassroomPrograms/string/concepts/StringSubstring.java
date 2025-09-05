package ClassroomPrograms.string.concepts;

public class StringSubstring {
    public static void main(String[] args) {

        String str="Java   Programming";
String sub1= str.substring(0,4); // prints from 0 to 4 index
String sub2= str.substring(5); // prints from index 5
String sub3= str.substring(5,14); // prints from 5 to 14 index

        System.out.println("Subtstring 1 : " +sub1);
        System.out.println("Subtstring 2 : " +sub2);
        System.out.println("Subtstring 3 : " +sub3);

    }
}
