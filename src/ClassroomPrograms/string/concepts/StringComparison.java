package ClassroomPrograms.string.concepts;

public class StringComparison {

    public static void main(String[] args) {

        String str1="java";
        String str2="jaVa";
        String str3="java";
        String str="Java programming";
        char ch;
        String r="";

        for(int i=0;i<str.length();i++)
        {
            ch=str.charAt(i);
         r=ch+r;
        }

        System.out.println(r);



        String upperCase=str.toUpperCase();
        String lowerCase=str.toLowerCase();


        System.out.println("str1.equals(str2) : "  +str1.equals(str2));
        System.out.println("str1.equalsIgnoreCase(str2) : "  +str1.equalsIgnoreCase(str2));
        System.out.println("str1.equals(str3) : "  +str1.equals(str3));
        System.out.println("str1==str3 : " +(str1==str3));
        System.out.println("Uppercase : "+upperCase);
        System.out.println("Lowercase : " +lowerCase);
      //  System.out.println(str.repeat(3));


    }
}
