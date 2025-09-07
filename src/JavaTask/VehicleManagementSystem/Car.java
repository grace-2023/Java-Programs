package JavaTask.VehicleManagementSystem;

public class Car extends  AbstractVehicle implements Vehicle{
    Car(String brand, int year) {
        super(brand, year);
    }

    @Override
    String describe(String motorName) {
        System.out.println("Motor Name is : " +motorName);
        return "motorName";
    }

    @Override
    public String startEngine(String engineName) {
        System.out.println("Engine Name is : " +engineName);
        return "engineName";
    }

    @Override
    public Integer getMaxSpeed(Integer speed) {
        System.out.println("Max speed : " +speed);
        return speed;

    }

    public static void main(String[] args) {
        Car car=new Car("Ford" , 2020);
        car.getMaxSpeed(110);
        car.startEngine("FordEngine");
        car.describe("Test Ford car");
        car.getInfo("");
    }
}
