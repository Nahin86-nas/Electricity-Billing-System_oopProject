package javaant;

import java.sql.ResultSet;
import java.sql.SQLException;

// ABSTRACTION:
// ElectricityBill, Bill abstract class-ke extend koreche.
// Actual electricity bill calculation ei subclass-e rakha hoyeche.
public class ElectricityBill extends Bill {

    @Override
    public int calculateTotalBill(int unitConsumed) throws SQLException {

        int totalBill = 0;

// Existing tax table theke charge read korar logic ekhane rakha hoyeche.
        
        String query = "select * from tax";

        server c = new server();
        ResultSet rs = c.s.executeQuery(query);

        while (rs.next()) {
            totalBill += unitConsumed * Integer.parseInt(rs.getString("cost_per_unit"));
            totalBill += Integer.parseInt(rs.getString("meter_rent"));
            totalBill += Integer.parseInt(rs.getString("service_charge"));
            totalBill += Integer.parseInt(rs.getString("service_tax"));
        }

        return totalBill;
    }
}
