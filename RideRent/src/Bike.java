public class Bike extends Vehicle {

  
    public Bike(String vehicleId, String name) {
        super(vehicleId, name);
    }

    
    public Bike(String vehicleId, String name, String status) {
        super(vehicleId, name, status);
    }

   
    @Override
    public String getType() {
        return "Bike";
    }

    @Override
    public int getCityRate() {
        return 150;
    }

    @Override
    public int getVillageRate() {
        return 100;
    }

    @Override
    public String getDescription() {
        return "Powerful two-wheeler for long rides";
    }
}
