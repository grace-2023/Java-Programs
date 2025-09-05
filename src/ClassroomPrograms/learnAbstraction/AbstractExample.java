package ClassroomPrograms.learnAbstraction;

public class AbstractExample {
    public static void main(String[] args) {
        Cow c=new Cow();
        c.makeSound();
        c.sleep();

        Dog d=new Dog();
        d.makeSound();
        d.sleep();
    }
}
