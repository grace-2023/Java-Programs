package ClassroomPrograms.string.concepts;

public class StringLength {

    public static void main(String[] args) {

        String str="Programming";
       int length= str.length();
        System.out.println("Length of the string : " +length);

        char firstChar=str.charAt(0);
        System.out.println("First Character : " +firstChar);

        char lastChar=str.charAt(length-1);
        System.out.println("Last Character : " +lastChar);

    }
}
