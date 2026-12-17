
public class Scooty extends Vehicle {

   
    public Scooty(String vehicleId, String name) {
        super(vehicleId, name);
    }

    public Scooty(String vehicleId, String name, String status) {
        super(vehicleId, name, status);
    }

   
    @Override
    public String getType() {
        return "Scooty";
    }

    @Override
    public int getCityRate() {
        return 100;
    }

    @Override
    public int getVillageRate() {
        return 80;
    }

    @Override
    public String getDescription() {
        return "Light, gearless and easy in traffic";
    }
}
