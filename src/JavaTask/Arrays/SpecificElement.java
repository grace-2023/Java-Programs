package JavaTask.Arrays;

public class SpecificElement {

    public static void main(String[] args) {

        int[] arrayOfElements={10,24,30,15,40};
        int number=25;

        for (int i=0;i<arrayOfElements.length;i++)
        {
            if(arrayOfElements[i]==number)
            {
                number=arrayOfElements[i];
            }
        }
        System.out.println("Array contains the specific number : "+number);
    }
}
