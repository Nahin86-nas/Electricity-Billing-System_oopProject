package javaant;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

// INHERITANCE: AdminAccount ebong CustomerAccount ei base class extend korbe.
public class Account {

    protected String username;
    protected String password;
    protected String meterNumber;

    public Account(String username, String password) {
        this.username = username;
        this.password = password;
    }

    // Common login checking logic duiti child class use korbe.
    public boolean authenticate(String accountType) throws SQLException {
        server c = new server();
        String query = "SELECT * FROM login WHERE username = ? AND password = ? AND login_as = ?";

        try (PreparedStatement pst = c.c.prepareStatement(query)) {
            pst.setString(1, username);
            pst.setString(2, password);
            pst.setString(3, accountType);

            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    meterNumber = rs.getString("meter_no");
                    return true;
                }
                return false;
            }
        } finally {
            if (c.c != null && !c.c.isClosed()) {
                c.c.close();
            }
        }
    }

    // Child class nijer dashboard open korbe.
    public void openDashboard() {
        // Child class-e implementation thakbe.
    }
}
