/*
 * Customer.java
 * -------------
 * Stores the details of one registered customer.
 * Encapsulation: private variables + public getters/setters.
 */
public class Customer {

    private String customerId;
    private String name;
    private String phone;
    private String licenceNumber;

    // Constructor
    public Customer(String customerId, String name, String phone, String licenceNumber) {
        this.customerId = customerId;
        this.name = name;
        this.phone = phone;
        this.licenceNumber = licenceNumber;
    }

    // ---------- Getters and Setters ----------
    public String getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getLicenceNumber() {
        return licenceNumber;
    }

    public void setLicenceNumber(String licenceNumber) {
        this.licenceNumber = licenceNumber;
    }

    // Overridden so the customer shows nicely inside drop-down lists
    @Override
    public String toString() {
        return customerId + " - " + name;
    }
}
