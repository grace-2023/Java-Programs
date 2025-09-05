package ClassroomPrograms.Array.programs;

public class SumOfArrays {
    public static void main(String[] args) {
        int[] arr={3,4,5,6,7,9};
        int sum=0;

        for(int i=0;i< arr.length;i++)
        {
            System.out.println("Given Numbers are : "+arr[i]);
            sum+=arr[i];


        }
        double average=(double)sum/arr.length;
        System.out.println("Total of numbers : " +sum);
        System.out.println("Average of numbers : " +average);
    }
}
