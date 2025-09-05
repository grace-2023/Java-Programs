package ClassroomPrograms.string.concepts;

public class StringReplace {
    public static void main(String[] args) {

        String str="Java Programming";

       String replacedStr= str.replace("java","phython");
        System.out.println("Replaced Strinng : " +replacedStr);

        String replacedchar= str.replace('a','o');
        System.out.println("Replaced Strinng : " +replacedchar);

       String replaceFirst= str.replaceFirst("ming","T");
        System.out.println("Replace FirstChar " +replaceFirst);
    }
}
