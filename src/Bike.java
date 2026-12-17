/*
 * Bike.java
 * ---------
 * CHILD CLASS of Vehicle (Inheritance).
 * Rates: City Rs.150/hour, Village Rs.100/hour
 */
public class Bike extends Vehicle {

    // Constructor for a new bike
    public Bike(String vehicleId, String name) {
        super(vehicleId, name);
    }

    // Constructor for a bike loaded from the file
    public Bike(String vehicleId, String name, String status) {
        super(vehicleId, name, status);
    }

    // ---------- Method Overriding ----------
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
