package ClassroomPrograms.string.concepts;

public class StringPalindrome {

    public static void main(String[] args) {
        String str="madam";
        String lowerCase=str.toLowerCase();
        System.out.println("Given String : " +lowerCase);
        char ch;
        String reverse="";

        for(int i=0;i<lowerCase.length();i++)
        {
            ch=lowerCase.charAt(i);
            reverse=ch+reverse;
        }
        System.out.println("Reverse of string is : " +reverse);
        System.out.println(lowerCase.equals(reverse));


    }
}
