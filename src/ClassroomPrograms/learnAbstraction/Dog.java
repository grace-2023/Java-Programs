package ClassroomPrograms.learnAbstraction;

public class Dog extends Animal{
    @Override
    void makeSound() {
        System.out.println("Bark..");
    }

    @Override
    void sleep() {
        System.out.println("Sleep well ");
    }

    void dance()
    {
        System.out.println("I will dance ");
    }
}
