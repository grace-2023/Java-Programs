package JavaTask.VehicleManagementSystem;

 abstract class AbstractVehicle {

     protected String brand;
     protected int year;

     abstract String describe(String motorName);

     public String getInfo(String combineBrandYear)
     {
         combineBrandYear=brand.concat(brand + " " +year);
         System.out.println("Display the combined brand and year : " +combineBrandYear);
         return combineBrandYear;
     }

     AbstractVehicle(String brand, int year)
     {
         this.brand=brand;
         this.year=year;
     }
}
