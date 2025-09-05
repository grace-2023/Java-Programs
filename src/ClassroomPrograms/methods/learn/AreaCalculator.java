package ClassroomPrograms.methods.learn;

public class AreaCalculator {


    public  int Square(int side)

    {

        int  area_of_Square;

        area_of_Square=side*side;

        return area_of_Square;
    }

    public int Rectangle(int length,int breadth)

    {

        int area_of_rectangle=length*breadth;

        System.out.println("Area of Rectangle : " +area_of_rectangle );

        return area_of_rectangle;
    }

    public double Circle(double radius)
    {

        double area_of_circle;

        area_of_circle=Math.PI*radius*radius;

        System.out.println("Area of Circle : " +area_of_circle );

        return area_of_circle;

    }

    public static void main(String[] args) {

        AreaCalculator area=new AreaCalculator();

        area.Circle(5);
        area.Rectangle(9,8);
       int value= area.Square(10);
        System.out.println(value);




    }
}
