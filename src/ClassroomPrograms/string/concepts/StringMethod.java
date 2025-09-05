package ClassroomPrograms.string.concepts;

public class StringMethod {

    public static void main(String[] args) {

        int myInt=123;
        double myDouble=98.6;
        boolean myBoolean=false;
        char[] myChars={'j','a','v','a'};

       String strFromInt= String.valueOf(myInt);
       String strFromDouble= String.valueOf(myDouble);
       String strFromBoolean= String.valueOf(myBoolean);
       String strFromChar= String.valueOf(myChars);

        System.out.println(strFromInt);
        System.out.println(strFromDouble);
        System.out.println(strFromBoolean);
        System.out.println(strFromChar);

    }
}
