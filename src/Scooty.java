/*
 * Scooty.java
 * -----------
 * CHILD CLASS of Vehicle (Inheritance).
 * Rates: City Rs.100/hour, Village Rs.80/hour
 */
public class Scooty extends Vehicle {

    // Constructor for a new scooty
    public Scooty(String vehicleId, String name) {
        super(vehicleId, name);
    }

    // Constructor for a scooty loaded from the file
    public Scooty(String vehicleId, String name, String status) {
        super(vehicleId, name, status);
    }

    // ---------- Method Overriding ----------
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
