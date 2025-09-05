package ClassroomPrograms.methods.learn;

public class ColorPrinter extends Printer {

    public void printString(String color)
    {
        String colors="Red";
        System.out.println("Print the overridden color");
    }

    public static void main(String[] args) {
        Printer p1=new Printer();
        ColorPrinter c1=new ColorPrinter();

        p1.printString("Green");
        c1.printString("Red");
        p1.printInt(001);
    }
}
