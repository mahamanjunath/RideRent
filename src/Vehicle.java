/*
 * Vehicle.java
 * ------------
 * ABSTRACT PARENT CLASS for every vehicle in RideRent.
 *
 * OOP concepts used here:
 *  - Abstraction   : Vehicle is "abstract", so we can never write "new Vehicle()".
 *                    It only describes WHAT every vehicle must have (type, rates).
 *  - Encapsulation : all variables are private and are accessed through getters/setters.
 *  - Constructors  : two constructors (constructor overloading).
 *  - Polymorphism  : getRate() calls getCityRate()/getVillageRate(), and Java decides
 *                    at runtime which child class version (Car, Bike, Scooty) to run.
 */
public abstract class Vehicle {

    // Private variables (Encapsulation)
    private String vehicleId;
    private String name;
    private String status;   // "Available", "Booked" or "Maintenance"

    // Constructor 1: used when a NEW vehicle is added (it starts as Available)
    public Vehicle(String vehicleId, String name) {
        this.vehicleId = vehicleId;
        this.name = name;
        this.status = "Available";
    }

    // Constructor 2: used when a vehicle is LOADED from the file (status is known)
    public Vehicle(String vehicleId, String name, String status) {
        this.vehicleId = vehicleId;
        this.name = name;
        this.status = status;
    }

    // ---------- Getters and Setters ----------
    public String getVehicleId() {
        return vehicleId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public boolean isAvailable() {
        return status.equals("Available");
    }

    // ---------- Abstract methods (every child class MUST override these) ----------
    public abstract String getType();

    public abstract int getCityRate();

    public abstract int getVillageRate();

    // ---------- Normal method that child classes can override ----------
    public String getDescription() {
        return "A vehicle available for rent.";
    }

    // Returns the hourly rate for the chosen location ("City" or "Village")
    public int getRate(String location) {
        if (location.equals("City")) {
            return getCityRate();      // runtime polymorphism: child's version runs
        } else {
            return getVillageRate();
        }
    }

    // Rent = hourly rate x number of hours
    public double calculateRent(String location, int hours) {
        return getRate(location) * hours;
    }

    // toString() is overridden so the vehicle shows nicely inside drop-down lists
    @Override
    public String toString() {
        return vehicleId + " - " + name + " (" + getType() + ")";
    }
}
