/*
 * Admin.java
 * ----------
 * Stores the admin username and password and checks the login.
 * The password is private, so no other class can read it (Encapsulation).
 *
 * Default login ->  Username: admin   Password: admin123
 */
public class Admin {

    private String username;
    private String password;

    // Constructor
    public Admin(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    // Returns true only if both username and password match
    public boolean login(String enteredUsername, String enteredPassword) {
        if (username.equals(enteredUsername) && password.equals(enteredPassword)) {
            return true;
        } else {
            return false;
        }
    }
}
