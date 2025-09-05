package ClassroomPrograms.constructor.learn;

public class ParameterizedConstruct {
    int id;
    String name;

    ParameterizedConstruct(int i,String n)
    {
        id=id;
        name=name;
    }

    void display()
    {
        System.out.println(id +" " +name);
    }

    public static void main(String[] args) {
        ParameterizedConstruct obj=new ParameterizedConstruct(123,"name");
       obj.display();
    }
}
