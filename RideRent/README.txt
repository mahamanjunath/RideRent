==============================================================
   RideRent - Vehicle Rental Management System
   3rd Semester CSE  |  Object-Oriented Programming Project
==============================================================

RideRent is a desktop application written 100% in Java.
It uses Java Swing for the screens, basic OOP for all logic,
ArrayList to store data in memory and simple text files to
save data permanently.


--------------------------------------------------------------
1. PROJECT FOLDER STRUCTURE
--------------------------------------------------------------

RideRent/
|
|-- .vscode/
|     settings.json        (tells VS Code that the code is in "src")
|
|-- src/
|     Main.java            (starting point - run this file)
|     Vehicle.java         (ABSTRACT parent class)
|     Car.java             (child of Vehicle: 5-seater / 7-seater)
|     Bike.java            (child of Vehicle)
|     Scooty.java          (child of Vehicle)
|     Customer.java        (customer details)
|     Booking.java         (one rental booking)
|     Payment.java         (final bill calculation)
|     Admin.java           (admin login)
|     RentalSystem.java    (main logic - holds all ArrayLists)
|     FileManager.java     (saves / loads text files)
|     RideRentGUI.java     (all Swing screens)
|
|-- data/                  (created automatically on first run)
|     vehicles.txt
|     customers.txt
|     bookings.txt
|
|-- screenshots/           (pictures of every screen for your report)
|-- README.txt             (this file)
|-- VIVA_GUIDE.txt         (file explanations, OOP map, viva Q&A)


--------------------------------------------------------------
2. WHAT YOU NEED
--------------------------------------------------------------

 a) Java JDK 11 or newer (JDK 17 or 21 recommended)
      Check in a terminal:   java -version
 b) Visual Studio Code
 c) "Extension Pack for Java" (by Microsoft) installed in VS Code

No database, no libraries, no internet needed.


--------------------------------------------------------------
3. HOW TO RUN IN VS CODE (green Run button)
--------------------------------------------------------------

 1. Open VS Code.
 2. File -> Open Folder... -> select the "RideRent" folder
    (the folder that contains "src" and README.txt).
 3. Wait a few seconds until the Java extension finishes loading
    (bottom status bar shows "Java: Ready").
 4. Open  src/Main.java
 5. Click the green Run button (top-right corner), or click the
    small "Run" link that appears above  public static void main.
 6. The RideRent window opens.

IMPORTANT: open the RideRent folder itself, not its parent folder.
The "data" folder is created inside RideRent the first time you run.

Running from a terminal instead (inside the RideRent folder):

    javac -d bin src/*.java
    java -cp bin Main


--------------------------------------------------------------
4. ADMIN LOGIN
--------------------------------------------------------------

    Username : admin
    Password : admin123


--------------------------------------------------------------
5. SCREENS AND FEATURES
--------------------------------------------------------------

 Dashboard        - 4 summary cards (total vehicles, available,
                    active bookings, completed bookings), rate chart,
                    recent bookings and quick-action buttons.
 Vehicles         - fleet shown as colour-coded cards with ID, type,
                    city/village rates and live status. Filter by type.
 Customers        - register a customer (name, 10-digit phone,
                    licence number) with validation; table of all
                    customers; "View Customer Details" shows their
                    booking history.
 Book a Vehicle   - choose customer, available vehicle, City/Village
                    and hours -> "Calculate Rent" shows the cost ->
                    "Confirm Booking" creates a booking ID (BK1001...)
                    and the vehicle becomes "Booked".
 Booking History  - all bookings with filter (All / Active / Completed).
                    "View Slip / Bill" opens the slip or final bill.
 Return Vehicle   - pick an active booking, enter extra km, late hours,
                    damage and traffic fines -> itemised bill ->
                    "Confirm Return" completes it and the vehicle
                    becomes "Available" again.
 Admin Panel      - login; revenue / customers / bookings / maintenance
                    cards; add vehicles, remove vehicles, toggle
                    maintenance; view all bookings and customers.

RATES (per hour)          CITY        VILLAGE
   5-Seater Car           Rs.300      Rs.220
   7-Seater Car           Rs.500      Rs.350
   Bike                   Rs.150      Rs.100
   Scooty                 Rs.100      Rs.80

EXTRA CHARGES AT RETURN
   Extra kilometre        Rs.15 per km
   Late return            Rs.100 per hour
   Damage charges         entered by staff
   Traffic fines          entered by staff


--------------------------------------------------------------
6. SUGGESTED DEMO FLOW (5 minutes)
--------------------------------------------------------------

 1. Dashboard  -> explain the summary cards and rate chart.
 2. Vehicles   -> show the fleet cards and the filter.
 3. Customers  -> register a new customer.
 4. Book       -> book Hyundai Creta, City, 5 hours = Rs.1500.
 5. Vehicles   -> Creta now shows BOOKED (orange).
 6. Return     -> 10 extra km, 2 late hours, Rs.500 damage,
                  Rs.300 fine -> final bill Rs.2650 -> confirm.
 7. History    -> booking now "Completed", click "View Slip / Bill".
 8. Admin      -> login, add a vehicle, toggle maintenance.
 9. Close the app and open it again -> everything is still saved.


--------------------------------------------------------------
7. RESET THE DATA
--------------------------------------------------------------

Close the app and delete the "data" folder. On the next run the
sample vehicles (Hyundai Creta, Toyota Innova, Royal Enfield,
Honda Activa and 4 more) and 2 sample customers are created again.


--------------------------------------------------------------
8. TROUBLESHOOTING
--------------------------------------------------------------

 * "Run" button missing  -> install "Extension Pack for Java" and
   make sure you opened the RideRent folder.
 * "java is not recognized" -> install a JDK (e.g. Microsoft Build
   of OpenJDK or Oracle JDK) and restart VS Code.
 * Red errors in VS Code after moving files -> press
   Ctrl+Shift+P -> "Java: Clean Java Language Server Workspace".
