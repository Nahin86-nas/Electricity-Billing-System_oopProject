package javaant;

import java.sql.SQLException;

// POLYMORPHISM: CardPayment overrides the parent class method.
public class CardPayment extends Payment {

    @Override
    public String processPayment(String meter, String month) throws SQLException {
        // Demo project: this updates the local bill status; it does not charge a real card.
        if (markBillAsPaid(meter, month)) {
            return "Card payment recorded successfully!";
        }

        return "No matching bill was found for this card payment.";
    }
}
