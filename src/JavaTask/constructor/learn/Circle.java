package JavaTask.constructor.learn;

public class Circle {
double radius;



    Circle(double radius) {
        this.radius=radius;
    }

public void calculate()
{
    double area_of_circle=Math.PI*radius*radius;
    double circumferenceOfCircle=2*Math.PI * radius;

    System.out.println("Area of circle : " +area_of_circle);
    System.out.println("Circumference of a cricle : " +circumferenceOfCircle);

    }

    public static void main(String[] args) {
        Circle c=new Circle(2);
        c.calculate();
    }
}
