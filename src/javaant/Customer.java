package javaant;

// ENCAPSULATION: Customer-er shob data private rakha hoyeche.
// Onno class theke data access korte getter ebong setter use korte hobe.
public class Customer {

    private String customerName;
    private String meterNumber;
    private String address;
    private String city;
    private String state;
    private String email;
    private String phoneNumber;
    private String meterLocation;
    private String meterType;
    private String billType;

    // Setter methods: Customer-er information set/store korar jonno.
    public void setCustomerName(String customerName) { this.customerName = customerName; }
    public void setMeterNumber(String meterNumber) { this.meterNumber = meterNumber; }
    public void setAddress(String address) { this.address = address; }
    public void setCity(String city) { this.city = city; }
    public void setState(String state) { this.state = state; }
    public void setEmail(String email) { this.email = email; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    public void setMeterLocation(String meterLocation) { this.meterLocation = meterLocation; }
    public void setMeterType(String meterType) { this.meterType = meterType; }
    public void setBillType(String billType) { this.billType = billType; }

    // Getter methods: Private information access korar jonno.
    public String getCustomerName() { return customerName; }
    public String getMeterNumber() { return meterNumber; }
    public String getAddress() { return address; }
    public String getCity() { return city; }
    public String getState() { return state; }
    public String getEmail() { return email; }
    public String getPhoneNumber() { return phoneNumber; }
    public String getMeterLocation() { return meterLocation; }
    public String getMeterType() { return meterType; }
    public String getBillType() { return billType; }
}
