import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

/*
 * RentalSystem.java
 * -----------------
 * The "brain" of RideRent. It keeps all vehicles, customers and bookings
 * in ArrayLists and contains all the main operations:
 *   add/remove vehicles, register customers, create bookings, return vehicles.
 *
 * The GUI only calls these methods. It does not change the lists directly.
 * After every change the data is saved to files using FileManager.
 */
public class RentalSystem {

    // ArrayList of the PARENT type: it can store Car, Bike and Scooty objects together
    private ArrayList<Vehicle> vehicles;
    private ArrayList<Customer> customers;
    private ArrayList<Booking> bookings;
    private Admin admin;
    private FileManager fileManager;

    // Constructor: loads saved data, or adds sample data on the very first run
    public RentalSystem() {
        fileManager = new FileManager();
        admin = new Admin("admin", "admin123");

        vehicles = fileManager.loadVehicles();
        customers = fileManager.loadCustomers();
        bookings = fileManager.loadBookings();

        if (vehicles.size() == 0) {
            addSampleData();
        }
    }

    // Sample vehicles and customers for the first run
    private void addSampleData() {
        // RUNTIME POLYMORPHISM: Vehicle references pointing to child objects
        Vehicle v1 = new Car("V101", "Hyundai Creta", 5);
        Vehicle v2 = new Car("V102", "Toyota Innova", 7);
        Vehicle v3 = new Bike("V103", "Royal Enfield");
        Vehicle v4 = new Scooty("V104", "Honda Activa");
        Vehicle v5 = new Car("V105", "Maruti Swift", 5);
        Vehicle v6 = new Car("V106", "Kia Carens", 7);
        Vehicle v7 = new Bike("V107", "Bajaj Pulsar");
        Vehicle v8 = new Scooty("V108", "TVS Jupiter");

        vehicles.add(v1);
        vehicles.add(v2);
        vehicles.add(v3);
        vehicles.add(v4);
        vehicles.add(v5);
        vehicles.add(v6);
        vehicles.add(v7);
        vehicles.add(v8);

        if (customers.size() == 0) {
            customers.add(new Customer("C101", "Rahul Sharma", "9876543210", "KA0120230001234"));
            customers.add(new Customer("C102", "Priya Nair", "9123456780", "KA0520210005678"));
        }
        saveAll();
    }

    // ===================== SAVE =====================

    public void saveAll() {
        fileManager.saveVehicles(vehicles);
        fileManager.saveCustomers(customers);
        fileManager.saveBookings(bookings);
    }

    // ===================== GETTERS =====================

    public ArrayList<Vehicle> getVehicles() {
        return vehicles;
    }

    public ArrayList<Customer> getCustomers() {
        return customers;
    }

    public ArrayList<Booking> getBookings() {
        return bookings;
    }

    public Admin getAdmin() {
        return admin;
    }

    // ===================== VEHICLE OPERATIONS =====================

    // Creates the correct child object depending on the type chosen by the admin
    public Vehicle addVehicle(String name, String type) {
        String id = generateVehicleId();
        Vehicle vehicle;

        if (type.equals("5-Seater Car")) {
            vehicle = new Car(id, name, 5);
        } else if (type.equals("7-Seater Car")) {
            vehicle = new Car(id, name, 7);
        } else if (type.equals("Bike")) {
            vehicle = new Bike(id, name);
        } else {
            vehicle = new Scooty(id, name);
        }

        vehicles.add(vehicle);
        fileManager.saveVehicles(vehicles);
        return vehicle;
    }

    // Removes a vehicle. Returns false if not found.
    public boolean removeVehicle(String vehicleId) {
        Vehicle vehicle = findVehicle(vehicleId);
        if (vehicle == null) {
            return false;
        }
        vehicles.remove(vehicle);
        fileManager.saveVehicles(vehicles);
        return true;
    }

    // Admin can put a vehicle under maintenance, or make it available again
    public void toggleMaintenance(Vehicle vehicle) {
        if (vehicle.getStatus().equals("Available")) {
            vehicle.setStatus("Maintenance");
        } else if (vehicle.getStatus().equals("Maintenance")) {
            vehicle.setStatus("Available");
        }
        fileManager.saveVehicles(vehicles);
    }

    public Vehicle findVehicle(String vehicleId) {
        for (int i = 0; i < vehicles.size(); i++) {
            if (vehicles.get(i).getVehicleId().equals(vehicleId)) {
                return vehicles.get(i);
            }
        }
        return null;
    }

    public ArrayList<Vehicle> getAvailableVehicles() {
        ArrayList<Vehicle> list = new ArrayList<Vehicle>();
        for (int i = 0; i < vehicles.size(); i++) {
            if (vehicles.get(i).isAvailable()) {
                list.add(vehicles.get(i));
            }
        }
        return list;
    }

    // Finds the biggest vehicle number used so far and adds 1 (V101 -> V102 ...)
    private String generateVehicleId() {
        int maxNumber = 100;
        for (int i = 0; i < vehicles.size(); i++) {
            String id = vehicles.get(i).getVehicleId();
            int number = Integer.parseInt(id.substring(1));   // "V105" -> 105
            if (number > maxNumber) {
                maxNumber = number;
            }
        }
        return "V" + (maxNumber + 1);
    }

    // ===================== CUSTOMER OPERATIONS =====================

    public Customer registerCustomer(String name, String phone, String licenceNumber) {
        String id = "C" + (101 + customers.size());
        Customer customer = new Customer(id, name, phone, licenceNumber);
        customers.add(customer);
        fileManager.saveCustomers(customers);
        return customer;
    }

    // Checks if a driving licence number is already registered
    public boolean isLicenceRegistered(String licenceNumber) {
        for (int i = 0; i < customers.size(); i++) {
            if (customers.get(i).getLicenceNumber().equalsIgnoreCase(licenceNumber)) {
                return true;
            }
        }
        return false;
    }

    public Customer findCustomer(String customerId) {
        for (int i = 0; i < customers.size(); i++) {
            if (customers.get(i).getCustomerId().equals(customerId)) {
                return customers.get(i);
            }
        }
        return null;
    }

    // ===================== BOOKING OPERATIONS =====================

    public Booking createBooking(Customer customer, Vehicle vehicle, String location, int hours) {
        String id = "BK" + (1001 + bookings.size());
        Booking booking = new Booking(id, customer, vehicle, location, hours, getCurrentDate());
        bookings.add(booking);

        // The vehicle is now booked, so it is no longer available
        vehicle.setStatus("Booked");

        saveAll();
        return booking;
    }

    // Completes the booking and makes the vehicle available again
    public void returnVehicle(Booking booking, Payment payment) {
        booking.completeBooking(payment);

        Vehicle vehicle = findVehicle(booking.getVehicleId());
        if (vehicle != null) {
            vehicle.setStatus("Available");
        }
        saveAll();
    }

    public Booking findBooking(String bookingId) {
        for (int i = 0; i < bookings.size(); i++) {
            if (bookings.get(i).getBookingId().equals(bookingId)) {
                return bookings.get(i);
            }
        }
        return null;
    }

    public ArrayList<Booking> getActiveBookings() {
        ArrayList<Booking> list = new ArrayList<Booking>();
        for (int i = 0; i < bookings.size(); i++) {
            if (bookings.get(i).isActive()) {
                list.add(bookings.get(i));
            }
        }
        return list;
    }

    // Counts how many bookings a customer has made
    public int countBookingsOfCustomer(String customerId) {
        int count = 0;
        for (int i = 0; i < bookings.size(); i++) {
            if (bookings.get(i).getCustomerId().equals(customerId)) {
                count++;
            }
        }
        return count;
    }

    // ===================== DASHBOARD COUNTS =====================

    public int getTotalVehicles() {
        return vehicles.size();
    }

    public int getAvailableCount() {
        return getAvailableVehicles().size();
    }

    public int getMaintenanceCount() {
        int count = 0;
        for (int i = 0; i < vehicles.size(); i++) {
            if (vehicles.get(i).getStatus().equals("Maintenance")) {
                count++;
            }
        }
        return count;
    }

    public int getActiveCount() {
        return getActiveBookings().size();
    }

    public int getCompletedCount() {
        return bookings.size() - getActiveCount();
    }

    // Total money earned from all completed bookings
    public double getTotalRevenue() {
        double total = 0;
        for (int i = 0; i < bookings.size(); i++) {
            if (!bookings.get(i).isActive()) {
                total = total + bookings.get(i).getFinalAmount();
            }
        }
        return total;
    }

    // Returns today's date and time, e.g. "08-12-2026 10:30 AM"
    public String getCurrentDate() {
        DateTimeFormatter format = DateTimeFormatter.ofPattern("dd-MM-yyyy hh:mm a");
        return LocalDateTime.now().format(format);
    }
}
