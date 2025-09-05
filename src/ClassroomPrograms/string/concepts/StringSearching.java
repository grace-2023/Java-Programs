package ClassroomPrograms.string.concepts;

public class StringSearching {

    public static void main(String[] args) {
        String str = "Java Programming";

        int index=str.indexOf("Program");
        System.out.println("Index of program : " +index);

        boolean containsText= str.contains("Java");
        System.out.println("Contains java : " +containsText);


    }
}
