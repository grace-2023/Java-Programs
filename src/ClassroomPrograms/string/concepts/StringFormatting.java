package ClassroomPrograms.string.concepts;

public class StringFormatting {

    public static void main(String[] args) {
        String name="Grace";
        int age=30;

       String formatttedString1= String.format("My name is %s and I am %d years old", name , age);
        System.out.println(formatttedString1);

        String formatttedString2= String.format("My name is %s and I am %d years old", name , age);
        System.out.println(formatttedString2);
    }
}
