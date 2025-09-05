package JavaTask.learnabstraction;

 class Motorcycle extends AbstractVehicle implements Vehicle  {

     Motorcycle(String brand, int year) {
         super(brand, year);
     }

     @Override
     String describe(String motorName)
     {

         System.out.println("Given MotorName is " +motorName);
         return "motorName";
     }

     @Override
     public String startEngine(String engineName) {
         engineName="Gaspline";
         System.out.println("Given engine name is : " +engineName);
         return engineName;
     }

     @Override
     public Integer getMaxSpeed(Integer speed) {
         speed=120;
         System.out.println("Given speed is " +speed);
         return speed;
     }
 }
