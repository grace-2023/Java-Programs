package ClassroomPrograms.Array.programs;

public class OddEvenNumbers {

    public static void main(String[] args) {
        int numbers[]={7,2,8,6,9,2};
        System.out.println("Odd numbers are ");
     for(int num:numbers) {
         if (num % 2 != 0) {
             System.out.println(num + " ");
         }
     }

        System.out.println("Even numbers are : ");
        for(int num:numbers) {
            if (num % 2 == 0)
            {
                System.out.println(num + " ");
            }
        }




    }
}
