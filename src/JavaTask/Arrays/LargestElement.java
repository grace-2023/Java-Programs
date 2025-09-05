package JavaTask.Arrays;

public class LargestElement {

    public static void main(String[] args) {
         int[] elementsOfArray={23,45,12,67,9};

         int largestNumber=0;

         for (int i=0;i<elementsOfArray.length;i++)
         {
             if(elementsOfArray[i]>largestNumber)
             {
                 largestNumber=elementsOfArray[i];
             }
         }
        System.out.println("Largest element : " +largestNumber);
    }
}
