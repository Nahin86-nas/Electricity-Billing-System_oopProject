package javaant;

import java.sql.PreparedStatement;
import java.sql.SQLException;

// POLYMORPHISM: Parent class for the available payment methods.
public abstract class Payment {

    // Child classes must provide their own payment-processing implementation.
    public abstract String processPayment(String meter, String month) throws SQLException;

    // Common database operation shared by the payment child classes.
    protected boolean markBillAsPaid(String meter, String month) throws SQLException {
        server c = new server();

        String query = "UPDATE bill SET bill_status = ? WHERE meter_no = ? AND month = ?";
        PreparedStatement pst = c.c.prepareStatement(query);
        pst.setString(1, "Paid");
        pst.setString(2, meter);
        pst.setString(3, month);

        int rowsUpdated = pst.executeUpdate();
        pst.close();
        c.c.close();

        return rowsUpdated > 0;
    }
}
