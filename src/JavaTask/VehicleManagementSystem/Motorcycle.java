package JavaTask.VehicleManagementSystem;

 class Motorcycle extends AbstractVehicle implements Vehicle  {

     Motorcycle(String brand, int year) {
         super(brand, year);
     }

     @Override
    public String describe(String motorName)
     {

         System.out.println("MotorName is " +motorName);
         return "motorName";
     }

     @Override
     public String startEngine(String engineName) {
         System.out.println("Engine name is : " +engineName);
         return engineName;
     }

     @Override
     public Integer getMaxSpeed(Integer speed) {
           System.out.println("Speed is " +speed);
         return speed;
     }

     public static void main(String[] args) {
         Motorcycle motorcycle=new Motorcycle("RoyalEnfield" , 2022);
         motorcycle.getMaxSpeed(110);
         motorcycle.startEngine("Test RoyalEnfield engine");
         motorcycle.describe("Test Royal Enfield");

     }
 }
