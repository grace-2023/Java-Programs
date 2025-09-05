package ClassroomPrograms.learnAbstraction;

public class Cow extends Animal{
    @Override
    void makeSound() {
        System.out.println("Cow will sound maaaaaaa");
    }

    @Override
    void sleep() {
        System.out.println("I will sleep in the garden ");
    }
}
