package javaant;

import java.sql.SQLException;

// POLYMORPHISM: BkashPayment provides a different implementation of the same method.
public class BkashPayment extends Payment {

    @Override
    public String processPayment(String meter, String month) throws SQLException {
        // Demo project: this updates the local bill status; it does not contact bKash.
        if (markBillAsPaid(meter, month)) {
            return "bKash payment recorded successfully!";
        }

        return "No matching bill was found for this bKash payment.";
    }
}
