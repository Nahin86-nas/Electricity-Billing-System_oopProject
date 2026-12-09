package javaant;

// INHERITANCE: AdminAccount, Account class-er common feature inherit kore.
public class AdminAccount extends Account {

    public AdminAccount(String username, String password) {
        super(username, password);
    }

    @Override
    public void openDashboard() {
        new adminclass();
    }
}
