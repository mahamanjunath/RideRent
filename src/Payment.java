/*
 * Payment.java
 * ------------
 * Calculates the FINAL BILL when a vehicle is returned.
 *
 * Final Amount = Original Rent
 *              + Extra Km x Rs.15
 *              + Late Hours x Rs.100
 *              + Damage Charges
 *              + Traffic Fines
 */
public class Payment {

    // Fixed charges (constants)
    public static final int EXTRA_KM_RATE = 15;     // Rs. per extra km
    public static final int LATE_HOUR_RATE = 100;   // Rs. per late hour

    private double rentAmount;
    private int extraKm;
    private int lateHours;
    private double damageCharge;
    private double trafficFine;

    // Constructor
    public Payment(double rentAmount, int extraKm, int lateHours,
                   double damageCharge, double trafficFine) {
        this.rentAmount = rentAmount;
        this.extraKm = extraKm;
        this.lateHours = lateHours;
        this.damageCharge = damageCharge;
        this.trafficFine = trafficFine;
    }

    // ---------- Calculations ----------
    public double getExtraKmCharge() {
        return extraKm * EXTRA_KM_RATE;
    }

    public double getLateCharge() {
        return lateHours * LATE_HOUR_RATE;
    }

    public double getFinalAmount() {
        return rentAmount + getExtraKmCharge() + getLateCharge() + damageCharge + trafficFine;
    }

    // ---------- Getters ----------
    public double getRentAmount() {
        return rentAmount;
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

    // Creates one line of the bill, e.g. "Original Rent        Rs.   1500.00"
    private String billLine(String label, double amount) {
        return String.format("%-28s Rs.%10.2f", label, amount) + "\n";
    }

    // Creates the full itemised bill as text
    public String generateBill(Booking booking) {
        String bill = "";
        bill += "==========================================\n";
        bill += "        RIDERENT - FINAL RENTAL BILL\n";
        bill += "==========================================\n";
        bill += "Booking ID     : " + booking.getBookingId() + "\n";
        bill += "Customer       : " + booking.getCustomerName() + "\n";
        bill += "Vehicle        : " + booking.getVehicleName() + "\n";
        bill += "Location       : " + booking.getLocation() + "\n";
        bill += "Rental Hours   : " + booking.getHours() + "\n";
        bill += "Booking Date   : " + booking.getBookingDate() + "\n";
        bill += "------------------------------------------\n";
        bill += billLine("Original Rent", rentAmount);
        bill += billLine("Extra Km (" + extraKm + " x Rs." + EXTRA_KM_RATE + ")", getExtraKmCharge());
        bill += billLine("Late Return (" + lateHours + " x Rs." + LATE_HOUR_RATE + ")", getLateCharge());
        bill += billLine("Damage Charges", damageCharge);
        bill += billLine("Traffic Fines", trafficFine);
        bill += "------------------------------------------\n";
        bill += billLine("FINAL AMOUNT", getFinalAmount());
        bill += "==========================================\n";
        return bill;
    }
}
