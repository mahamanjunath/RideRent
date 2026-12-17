/*
 * Booking.java
 * ------------
 * Stores one rental booking.
 * When the vehicle is returned, the extra charges and final amount are also saved here.
 *
 * Two constructors (constructor overloading):
 *  1. For a NEW booking (takes Customer and Vehicle objects)
 *  2. For a booking LOADED from the file (takes plain values)
 */
public class Booking {

    private String bookingId;
    private String customerId;
    private String customerName;
    private String vehicleId;
    private String vehicleName;
    private String location;      // "City" or "Village"
    private int hours;
    private String bookingDate;
    private double estimatedAmount;
    private String status;        // "Active" or "Completed"

    // These are filled only when the vehicle is returned
    private int extraKm;
    private int lateHours;
    private double damageCharge;
    private double trafficFine;
    private double finalAmount;

    // Constructor 1: create a new booking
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

    // Constructor 2: rebuild a booking that was saved in the file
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

    // Called when the vehicle is returned. Copies the bill values into the booking.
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

    // Creates a text slip that is shown after booking is confirmed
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

    // ---------- Getters ----------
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

    // ---------- Setters (used when loading a completed booking from the file) ----------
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

    // Shown inside the "Return Vehicle" drop-down list
    @Override
    public String toString() {
        return bookingId + " - " + vehicleName + " (" + customerName + ")";
    }
}
