import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

/*
 * FileManager.java
 * ----------------
 * Saves and loads all data using simple TEXT FILES, so nothing is lost
 * when the application is closed.
 *
 * Files are stored inside the "data" folder:
 *   data/vehicles.txt   ->  id|name|type|status
 *   data/customers.txt  ->  id|name|phone|licence
 *   data/bookings.txt   ->  one booking per line (15 values separated by |)
 *
 * Each value in a line is separated by the "|" symbol.
 */
public class FileManager {

    private static final String FOLDER = "data";
    private static final String VEHICLE_FILE = "data/vehicles.txt";
    private static final String CUSTOMER_FILE = "data/customers.txt";
    private static final String BOOKING_FILE = "data/bookings.txt";

    // Constructor: creates the "data" folder if it does not exist yet
    public FileManager() {
        File folder = new File(FOLDER);
        if (!folder.exists()) {
            folder.mkdir();
        }
    }

    // ===================== VEHICLES =====================

    public void saveVehicles(ArrayList<Vehicle> vehicles) {
        try {
            PrintWriter writer = new PrintWriter(new FileWriter(VEHICLE_FILE));
            for (int i = 0; i < vehicles.size(); i++) {
                Vehicle v = vehicles.get(i);
                writer.println(v.getVehicleId() + "|" + v.getName() + "|" + v.getType() + "|" + v.getStatus());
            }
            writer.close();
        } catch (IOException e) {
            System.out.println("Error saving vehicles: " + e.getMessage());
        }
    }

    public ArrayList<Vehicle> loadVehicles() {
        ArrayList<Vehicle> vehicles = new ArrayList<Vehicle>();
        File file = new File(VEHICLE_FILE);
        if (!file.exists()) {
            return vehicles;   // first run: no file yet
        }

        try {
            BufferedReader reader = new BufferedReader(new FileReader(file));
            String line = reader.readLine();
            while (line != null) {
                // split("\\|") breaks the line at every "|" symbol
                String[] parts = line.split("\\|");
                if (parts.length == 4) {
                    String id = parts[0];
                    String name = parts[1];
                    String type = parts[2];
                    String status = parts[3];

                    // A Vehicle reference can hold any child object (Polymorphism)
                    Vehicle vehicle = null;
                    if (type.equals("5-Seater Car")) {
                        vehicle = new Car(id, name, 5, status);
                    } else if (type.equals("7-Seater Car")) {
                        vehicle = new Car(id, name, 7, status);
                    } else if (type.equals("Bike")) {
                        vehicle = new Bike(id, name, status);
                    } else if (type.equals("Scooty")) {
                        vehicle = new Scooty(id, name, status);
                    }

                    if (vehicle != null) {
                        vehicles.add(vehicle);
                    }
                }
                line = reader.readLine();
            }
            reader.close();
        } catch (IOException e) {
            System.out.println("Error loading vehicles: " + e.getMessage());
        }
        return vehicles;
    }

    // ===================== CUSTOMERS =====================

    public void saveCustomers(ArrayList<Customer> customers) {
        try {
            PrintWriter writer = new PrintWriter(new FileWriter(CUSTOMER_FILE));
            for (int i = 0; i < customers.size(); i++) {
                Customer c = customers.get(i);
                writer.println(c.getCustomerId() + "|" + c.getName() + "|" + c.getPhone() + "|" + c.getLicenceNumber());
            }
            writer.close();
        } catch (IOException e) {
            System.out.println("Error saving customers: " + e.getMessage());
        }
    }

    public ArrayList<Customer> loadCustomers() {
        ArrayList<Customer> customers = new ArrayList<Customer>();
        File file = new File(CUSTOMER_FILE);
        if (!file.exists()) {
            return customers;
        }

        try {
            BufferedReader reader = new BufferedReader(new FileReader(file));
            String line = reader.readLine();
            while (line != null) {
                String[] parts = line.split("\\|");
                if (parts.length == 4) {
                    customers.add(new Customer(parts[0], parts[1], parts[2], parts[3]));
                }
                line = reader.readLine();
            }
            reader.close();
        } catch (IOException e) {
            System.out.println("Error loading customers: " + e.getMessage());
        }
        return customers;
    }

    // ===================== BOOKINGS =====================

    public void saveBookings(ArrayList<Booking> bookings) {
        try {
            PrintWriter writer = new PrintWriter(new FileWriter(BOOKING_FILE));
            for (int i = 0; i < bookings.size(); i++) {
                Booking b = bookings.get(i);
                writer.println(b.getBookingId() + "|" + b.getCustomerId() + "|" + b.getCustomerName() + "|"
                        + b.getVehicleId() + "|" + b.getVehicleName() + "|" + b.getLocation() + "|"
                        + b.getHours() + "|" + b.getBookingDate() + "|" + b.getEstimatedAmount() + "|"
                        + b.getStatus() + "|" + b.getExtraKm() + "|" + b.getLateHours() + "|"
                        + b.getDamageCharge() + "|" + b.getTrafficFine() + "|" + b.getFinalAmount());
            }
            writer.close();
        } catch (IOException e) {
            System.out.println("Error saving bookings: " + e.getMessage());
        }
    }

    public ArrayList<Booking> loadBookings() {
        ArrayList<Booking> bookings = new ArrayList<Booking>();
        File file = new File(BOOKING_FILE);
        if (!file.exists()) {
            return bookings;
        }

        try {
            BufferedReader reader = new BufferedReader(new FileReader(file));
            String line = reader.readLine();
            while (line != null) {
                String[] p = line.split("\\|");
                if (p.length == 15) {
                    // Convert text back into numbers
                    int hours = Integer.parseInt(p[6]);
                    double estimated = Double.parseDouble(p[8]);

                    Booking booking = new Booking(p[0], p[1], p[2], p[3], p[4], p[5],
                            hours, p[7], estimated, p[9]);

                    booking.setExtraKm(Integer.parseInt(p[10]));
                    booking.setLateHours(Integer.parseInt(p[11]));
                    booking.setDamageCharge(Double.parseDouble(p[12]));
                    booking.setTrafficFine(Double.parseDouble(p[13]));
                    booking.setFinalAmount(Double.parseDouble(p[14]));

                    bookings.add(booking);
                }
                line = reader.readLine();
            }
            reader.close();
        } catch (IOException e) {
            System.out.println("Error loading bookings: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("A booking line in the file is damaged: " + e.getMessage());
        }
        return bookings;
    }
}
