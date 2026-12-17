public class Booking {

    private String bookingId;
    private String customerId;
    private String customerName;
    private String vehicleId;
    private String vehicleName;
    private String location;     
    private int hours;
    private String bookingDate;
    private double estimatedAmount;
    private String status;        

    private int extraKm;
    private int lateHours;
    private double damageCharge;
    private double trafficFine;
    private double finalAmount;


    public Booking(String bookingId, Customer customer, Vehicle vehicle,
                   String location, int hours, String bookingDate) {
        this.bookingId = bookingId;
        this.customerId = customer.getCustomerId();
        this.customerName = customer.getName();
        this.vehicleId = vehicle.getVehicleId();
        this.vehicleName = vehicle.getName();
        this.location = location;
        this.hours = hours;
        this.bookingDate = bookingDate;
        this.estimatedAmount = vehicle.calculateRent(location, hours);
        this.status = "Active";
    }

    
    public Booking(String bookingId, String customerId, String customerName,
                   String vehicleId, String vehicleName, String location,
                   int hours, String bookingDate, double estimatedAmount, String status) {
        this.bookingId = bookingId;
        this.customerId = customerId;
        this.customerName = customerName;
        this.vehicleId = vehicleId;
        this.vehicleName = vehicleName;
        this.location = location;
        this.hours = hours;
        this.bookingDate = bookingDate;
        this.estimatedAmount = estimatedAmount;
        this.status = status;
    }

    
    public void completeBooking(Payment payment) {
        this.extraKm = payment.getExtraKm();
        this.lateHours = payment.getLateHours();
        this.damageCharge = payment.getDamageCharge();
        this.trafficFine = payment.getTrafficFine();
        this.finalAmount = payment.getFinalAmount();
        this.status = "Completed";
    }

    public boolean isActive() {
        return status.equals("Active");
    }

    
    public String getBookingSlip() {
        String slip = "";
        slip += "==========================================\n";
        slip += "         RIDERENT - BOOKING SLIP\n";
        slip += "==========================================\n";
        slip += "Booking ID     : " + bookingId + "\n";
        slip += "Booking Date   : " + bookingDate + "\n";
        slip += "Customer       : " + customerName + " (" + customerId + ")\n";
        slip += "Vehicle        : " + vehicleName + " (" + vehicleId + ")\n";
        slip += "Location       : " + location + "\n";
        slip += "Rental Hours   : " + hours + "\n";
        slip += "Status         : " + status + "\n";
        slip += "------------------------------------------\n";
        slip += "Estimated Rent : Rs. " + String.format("%.2f", estimatedAmount) + "\n";
        slip += "==========================================\n";
        return slip;
    }

    
    public String getBookingId() {
        return bookingId;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getVehicleId() {
        return vehicleId;
    }

    public String getVehicleName() {
        return vehicleName;
    }

    public String getLocation() {
        return location;
    }

    public int getHours() {
        return hours;
    }

    public String getBookingDate() {
        return bookingDate;
    }

    public double getEstimatedAmount() {
        return estimatedAmount;
    }

    public String getStatus() {
        return status;
    }

    public int getExtraKm() {
        return extraKm;
    }

    public int getLateHours() {
        return lateHours;
    }

    public double getDamageCharge() {
        return damageCharge;
    }

    public double getTrafficFine() {
        return trafficFine;
    }

    public double getFinalAmount() {
        return finalAmount;
    }


    public void setExtraKm(int extraKm) {
        this.extraKm = extraKm;
    }

    public void setLateHours(int lateHours) {
        this.lateHours = lateHours;
    }

    public void setDamageCharge(double damageCharge) {
        this.damageCharge = damageCharge;
    }

    public void setTrafficFine(double trafficFine) {
        this.trafficFine = trafficFine;
    }

    public void setFinalAmount(double finalAmount) {
        this.finalAmount = finalAmount;
    }

   
    @Override
    public String toString() {
        return bookingId + " - " + vehicleName + " (" + customerName + ")";
    }
}
