package ClassroomPrograms.string.concepts;

public class CountString {
    public static void main(String[] args) {
        String str="The best of both worlds";
        String removeSpace= str.replaceAll(" ","");
        System.out.println("Total number of Character in the given string :" +removeSpace.length());

    }
}
