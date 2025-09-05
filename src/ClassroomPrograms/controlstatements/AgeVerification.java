package ClassroomPrograms.controlstatements;

public class AgeVerification {
    public static void main(String[] args) {
        int age =66;

        if(age <18)
        {
            System.out.println("Given Age is " + age + " : Not egligible for voting");
        }else if((age>=18) && !(age>=65))
        {
            System.out.println("Given Age is " + age + " : Eligible for voting");
        }else {
            System.out.println("Given Age is " + age + " : Senior citizen voters");
        }
    }
}
