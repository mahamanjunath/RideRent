/*
 * Car.java
 * --------
 * CHILD CLASS of Vehicle (Inheritance: "Car extends Vehicle").
 * One Car class handles both 5-seater and 7-seater cars using the "seats" variable.
 *
 * Rates:
 *   5-Seater -> City Rs.300/hour, Village Rs.220/hour
 *   7-Seater -> City Rs.500/hour, Village Rs.350/hour
 */
public class Car extends Vehicle {

    private int seats;   // 5 or 7

    // Constructor for a new car. "super" calls the Vehicle constructor.
    public Car(String vehicleId, String name, int seats) {
        super(vehicleId, name);
        this.seats = seats;
    }

    // Constructor for a car loaded from the file
    public Car(String vehicleId, String name, int seats, String status) {
        super(vehicleId, name, status);
        this.seats = seats;
    }

    public int getSeats() {
        return seats;
    }

    // ---------- Method Overriding ----------
    @Override
    public String getType() {
        if (seats == 7) {
            return "7-Seater Car";
        } else {
            return "5-Seater Car";
        }
    }

    @Override
    public int getCityRate() {
        if (seats == 7) {
            return 500;
        } else {
            return 300;
        }
    }

    @Override
    public int getVillageRate() {
        if (seats == 7) {
            return 350;
        } else {
            return 220;
        }
    }

    @Override
    public String getDescription() {
        if (seats == 7) {
            return "Spacious car for family and group trips";
        } else {
            return "Comfortable car for city and highway";
        }
    }
}
