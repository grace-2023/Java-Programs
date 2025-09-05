package ClassroomPrograms.string.concepts;

public class StringIteration {

    static String str="Hello";

    public static void toCharArrayExample()
    {
        System.out.println(" Using char array for-each Loop ");
        for (char charString:str.toCharArray())
        {
            System.out.println(charString);
        }
    }

    public static void charAtExample()
    {
        System.out.println(" Using char array for Loop ");
        for (int i=0;i<str.length();i++)
        {
            System.out.println(str.charAt(i));
        }
    }

    public static void main(String[] args) {
        toCharArrayExample();
        charAtExample();
    }
}
