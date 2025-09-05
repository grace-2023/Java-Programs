package ClassroomPrograms.methods.learn;

public class Calculator {

    //Add two integers
    //Add three integers
    //Add two doubles
    //Add a String with an integer (concatenation)

    public void addTwoInteger(int num1 , int num2)
    {
        int add_Two_Integer;

        add_Two_Integer =num1+num2;
        System.out.println("Add two integers : " +add_Two_Integer);

    }

    public void addThreeInteger(int num3 , int num4, int num5)
    {
        int add_Three_Integer;

        add_Three_Integer =num3+num4+num5;
        System.out.println("Add three integers : " +add_Three_Integer);

    }

    public void addTwoDoubles(double num6 , double num7)
    {
        double add_two_doubles;

        add_two_doubles =num7+num6;
        System.out.println("Add two doubles : " +add_two_doubles);

    }

    //Add string with integer

    public void addStringWithInt(String name, int number)
    {

        System.out.println("Add a String with an integer : " +name+ " Employee id is " + number);

    }

//Multiply two integers
//Multiply an integer with a double

    public void multiplyTwoInteger(int multiply1 , int multiply2) {

        //Multiply two integers

        int multiply_two_Integer;
        multiply_two_Integer = multiply1 * multiply2;
        System.out.println("Multiply two integers : " + multiply_two_Integer);
    }

    public void multiply_Integer_Double( int multiply3, double multiply4) {

        double multiply_integer_double;
        multiply_integer_double = (double) multiply3 * multiply4;
        System.out.println("Multiply an integer with a double : " + multiply_integer_double);
    }

    public void multiply_Three_Integer(int multiply5,int multiply6,int multiply7)
    {
        int multiply_three_Integer;
        multiply_three_Integer =multiply5*multiply6*multiply7;
        System.out.println("Multiply three integers : " +multiply_three_Integer);


        //Multiply an integer with a double

    }

    public static void main(String[] args) {
        Calculator calculate=new Calculator();
        calculate.addTwoInteger(2,3);
        calculate.addThreeInteger(4, 5,6);
        calculate.addTwoDoubles(6.9,6.8);
        calculate.addStringWithInt("Grace",1224);
        calculate.multiplyTwoInteger(5,5);
        calculate.multiply_Integer_Double(5,9.0007);
        calculate.multiply_Three_Integer(80,9,22);

    }


}
