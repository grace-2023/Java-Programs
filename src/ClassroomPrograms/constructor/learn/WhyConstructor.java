package ClassroomPrograms.constructor.learn;

public class WhyConstructor {

    int num;
    String name;
    boolean status;

    WhyConstructor()
    {
        System.out.println("This is no arg constructor");
    }

    WhyConstructor(int num,String name,boolean status )
    {
        this.num=num;
        this.name=name;
        this.status=status;
    }

    WhyConstructor (int num,boolean status)
    {
        this.num=num;
        this.status=status;
    }

    void display()
    {

        System.out.println(num + " " +name+ " " +status);
    }

    public static void main(String[] args) {
        WhyConstructor constructor1=new WhyConstructor();
        WhyConstructor constructor2=new WhyConstructor(123,"Grace",true);
        WhyConstructor constructor3=new WhyConstructor(123,true);

        System.out.println(constructor1.num);
        System.out.println(constructor1.name);
        System.out.println(constructor1.status);
        System.out.println(constructor2.num);
        System.out.println(constructor2.name);
        System.out.println(constructor2.status);
        System.out.println(constructor3.num);
        System.out.println(constructor3.status);
        System.out.println(constructor3.name);

        constructor3.display();
    }
}
