package ClassroomPrograms.constructor.learn;

public class constructorcallthis {

    String name;
    int id ;

    constructorcallthis()
    {
        this("defaultname",101);
        System.out.println("No argument constructor");

    }

    constructorcallthis(String name , int id)
    {
        this.name=name;
        this.id=id;
        System.out.println("parameterized constructor call");
    }


    void display()
    {
        System.out.println(name + " " +id);
    }

    public static void main(String[] args) {
        constructorcallthis cc=new constructorcallthis();
        cc.display();
    }

}
