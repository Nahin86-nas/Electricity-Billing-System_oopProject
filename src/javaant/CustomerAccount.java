package javaant;

// INHERITANCE: CustomerAccount, Account class-er common feature inherit kore.
public class CustomerAccount extends Account {

    public CustomerAccount(String username, String password) {
        super(username, password);
    }

    @Override
    public void openDashboard() {
        new customerclass(meterNumber);
    }
}
