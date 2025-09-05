package ClassroomPrograms.learnAbstraction;

abstract class Animal {
    abstract  void makeSound();
    abstract void sleep();

    void  eat()
    {
        System.out.println("Eating...");
    }
}
