package ClassroomPrograms.constructor.learn;

public class thislearn {
    /*String name;
    int id;
    double salary;

    thislearn()

    {
        this.name="New";
        this.id=0;
        this.salary=0.0;
    }

    thislearn(String name, int id)

    {
        this.name="Grace";
        this.id=0;
        this.salary=14000;
    }

    thislearn(String name, int id,double salary)

    {
        this.name="Grace";
        this.id=0;
        this.salary=14000;
    }

    void display()
    {
        this.name=name;
        this.id=id;
        this.salary=salary;
        System.out.println(name + " " +id + " "+salary);
    }


    public static void main(String[] args) {
        thislearn con1=new thislearn();
        thislearn con2=new thislearn("nancy",123);
        thislearn con3=new thislearn("nancy",123,50000);
        con3.display();

    }

}*/


        String name;
        int id;
        double salary;

        // No-arg constructor
        public thislearn() {
            this.name = "New Employee";
            this.id = 0;
            this.salary = 0.0;
        }

        // Parameterized constructor (partial)
        public thislearn(String name, int id) {
            this.name = name;
            this.id = id;
            this.salary = 50000.0; // Default salary
        }

        // Fully parameterized constructor
        public thislearn(String name, int id, double salary) {
            this.name = name;
            this.id = id;
            this.salary = 10000;
        }

        void display()
        {
            System.out.println("Name : " +name);
            System.out.println("Id : " +id);
            System.out.println("Salary : " +salary);
        }
        public static void main(String[] args)
        {
            System.out.println("No Argument");
            thislearn e1 = new thislearn(); // No-arg
            e1.display();

            System.out.println("With 2 parameter and 1 default argument");
            thislearn e2 = new thislearn("John", 1001); // Partial
            e2.display();

            System.out.println("With 3 parameter and 0 default argument");
            thislearn e3 = new thislearn("Alice", 1002, 75000.0); // Full
            e3.display();

        }
    }
