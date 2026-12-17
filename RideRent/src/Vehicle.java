
public abstract class Vehicle {

    
    private String vehicleId;
    private String name;
    private String status;   

    public Vehicle(String vehicleId, String name) {
        this.vehicleId = vehicleId;
        this.name = name;
        this.status = "Available";
    }

    
    public Vehicle(String vehicleId, String name, String status) {
        this.vehicleId = vehicleId;
        this.name = name;
        this.status = status;
    }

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
