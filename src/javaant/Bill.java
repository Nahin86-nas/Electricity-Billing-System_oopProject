package javaant;

import java.sql.SQLException;

// ABSTRACTION:
// Bill calculation-er rule define kora hocche.
// Actual calculation ekhane deya hoyni; subclass implementation korbe.
public abstract class Bill {

    // Abstract method: subclass-e ei method-er body thakbe.
    public abstract int calculateTotalBill(int unitConsumed) throws SQLException;
}
