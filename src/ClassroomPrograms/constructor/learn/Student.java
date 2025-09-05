package ClassroomPrograms.constructor.learn;

public class Student {

    String name ;
    int age ;

    Student()
    {
        System.out.println("Default value of name : " +name);
        System.out.println("Default value of age : " +age);
    }

    Student(String name , int age)
    {
        this.name=name;
        this.age=age;
        System.out.println("Name is " +name);
        System.out.println("Age is " +age);
    }

    public static void main(String[] args) {
        Student details =new Student();
        Student details1 =new Student("Miffy" , 1);
    }
}
