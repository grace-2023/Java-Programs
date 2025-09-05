package ClassroomPrograms.string.concepts;

public class PrintReverseString {

    public static void main(String[] args) {

        String str="hello";
        String r=""; //empty string
        char ch;

        for(int i=0; i<str.length();i++)

        {
           ch=str.charAt(i);
           r=ch+r;
        }
        System.out.println("Reverse of given String " +str+ " is ");
        System.out.println(r);

    }
}
