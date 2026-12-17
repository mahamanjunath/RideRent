
public class Car extends Vehicle {

    private int seats;   

    
    public Car(String vehicleId, String name, int seats) {
        super(vehicleId, name);
        this.seats = seats;
    }

    
    public Car(String vehicleId, String name, int seats, String status) {
        super(vehicleId, name, status);
        this.seats = seats;
    }

    public int getSeats() {
        return seats;
    }

    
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
