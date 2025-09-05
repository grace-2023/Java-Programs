package JavaTask.Strings;

public class CountVowels {

    public static void main(String[] args) {

        String sentence="Hello World";
        sentence =sentence.toLowerCase();
       int count=0;

        for (int i=0;i<sentence.length();i++)
        {
          char ch=sentence.charAt(i);
        if(ch=='a' || ch=='e' || ch=='i'|| ch=='o' || ch=='u')
        {
          count++;
        }
        }
        System.out.println("Number of Vowels in " +sentence + " : "+count);


    }
}
