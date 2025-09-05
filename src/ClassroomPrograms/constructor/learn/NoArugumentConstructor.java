package ClassroomPrograms.constructor.learn;

public class NoArugumentConstructor {

    String name;
    NoArugumentConstructor()
    {
        name="Unknown";
        System.out.println("This is Constructor calling");
    }
    void display()
    {
        System.out.println("Display the name given in the constructor is " +name);
    }

    public static void main(String[] args) {
        NoArugumentConstructor construct1=new NoArugumentConstructor();
        construct1.display();
    }


}
