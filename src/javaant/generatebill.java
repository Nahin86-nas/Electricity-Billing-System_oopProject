
package javaant;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class generatebill extends JPanel implements ActionListener {

    String meter;

    JButton bill;
    Choice cmonth;
    JTextArea area;
    JButton print;

    generatebill(String meter) {

        this.meter = meter;

        // Main Panel Design
        setLayout(null);
        setBounds(0, 0, 500, 800);
        setBackground(Color.WHITE);

        // Heading
        JLabel heading = new JLabel("Generate Bill");
        heading.setFont(new Font("SansSerif", Font.BOLD, 22));
        heading.setBounds(570, 25, 200, 35);
        add(heading);

        // Meter Number
        JLabel meternumber = new JLabel("Meter Number: " + meter);
        meternumber.setFont(new Font("SansSerif", Font.BOLD, 15));
        meternumber.setBounds(435, 85, 250, 30);
        add(meternumber);

        // Month Selection
        JLabel monthlabel = new JLabel("Select Month:");
        monthlabel.setFont(new Font("SansSerif", Font.PLAIN, 14));
        monthlabel.setBounds(435, 130, 100, 30);
        add(monthlabel);

        cmonth = new Choice();

        cmonth.add("January");
        cmonth.add("February");
        cmonth.add("March");
        cmonth.add("April");
        cmonth.add("May");
        cmonth.add("June");
        cmonth.add("July");
        cmonth.add("August");
        cmonth.add("September");
        cmonth.add("October");
        cmonth.add("November");
        cmonth.add("December");

        cmonth.setBounds(540, 130, 280, 30);
        add(cmonth);

        // Bill Text Area
        area = new JTextArea();

        area.setText(
            "\n\n\n\t--------Click on the---------\n" +
            "\t Generate Bill Button to get\n" +
            "\tthe bill of the Selected Month"
        );

        area.setFont(new Font("SansSerif", Font.ITALIC, 16));
        area.setEditable(false);

        JScrollPane pane = new JScrollPane(area);
        pane.setBounds(425, 185, 450, 510);
        add(pane);

        // Generate Bill Button
        bill = new JButton("Generate Bill");
        bill.setFont(new Font("SansSerif", Font.BOLD, 15));
        bill.setBounds(430, 720, 200, 40);
        bill.addActionListener(this);
        add(bill);
        
        print = new JButton("Print Bill");
        print.addActionListener(this);
        print.setFont(new Font("SansSerif", Font.BOLD, 15));
        print.setBounds(670, 720, 200, 40);
        add(print);

    }

    
    
    @Override
    public void actionPerformed(ActionEvent ae) {

        // Print Bill
        if (ae.getSource() == print) {

            try {
                area.print();

            } catch (Exception e) {
                e.printStackTrace();
            }

            return;
        }

        // Generate Bill
        if (ae.getSource() == bill) {

            try {

                server c = new server();

                String month = cmonth.getSelectedItem();

                area.setText(
                    "\tReliance Power Limited\n" +
                    "ELECTRICITY BILL GENERATED FOR THE MONTH\n" +
                    "\tOF " + month.toUpperCase() + "\n\n"
                );

                // Customer Information
                ResultSet rs = c.s.executeQuery(
                    "SELECT * FROM customer WHERE meter_no = '" + meter + "'"
                );

                if (rs.next()) {

                    area.append("\n    Customer Name: " + rs.getString("name"));
                    area.append("\n    Meter Number: " + rs.getString("meter_no"));
                    area.append("\n    Address: " + rs.getString("address"));
                    area.append("\n    City: " + rs.getString("city"));
                    area.append("\n    State: " + rs.getString("state"));
                    area.append("\n    Email: " + rs.getString("email"));
                    area.append("\n    Phone: " + rs.getString("phn_no"));

                    area.append("\n---------------------------------------------------\n");

                    area.append("\n    Meter Location: " + rs.getString("meter_location"));
                    area.append("\n    Meter Type: " + rs.getString("meter_type"));
                    area.append("\n    Bill Type: " + rs.getString("bill_type"));

                    area.append("\n---------------------------------------------------\n");

                }

                // Tax Information
                rs = c.s.executeQuery("SELECT * FROM tax");

                if (rs.next()) {

                    area.append("\n    Cost Per Unit: " + rs.getString("cost_per_unit"));
                    area.append("\n    Meter Rent: " + rs.getString("meter_rent"));
                    area.append("\n    Service Charge: " + rs.getString("service_charge"));
                    area.append("\n    Service Tax: " + rs.getString("service_tax"));

                    area.append("\n---------------------------------------------------\n");

                }

                // Bill Information
                rs = c.s.executeQuery(
                    "SELECT * FROM bill WHERE meter_no = '" + meter +
                    "' AND month = '" + month + "'"
                );

                if (rs.next()) {

                    area.append("\n    Current Month: " + rs.getString("month"));
                    area.append("\n    Units Consumed: " + rs.getString("units"));
                    area.append("\n    Total Charges: " + rs.getString("total_bill"));

                    area.append("\n---------------------------------------------------");

                    area.append("\n    Total Payable: " + rs.getString("total_bill"));

                    area.append("\n\n");

                } else {

                    area.append("\n\n    No Bill Found For " + month + "!");
                    area.append("\n    Please Generate The Bill First.");

                }

            } catch (Exception e) {

                e.printStackTrace();

                JOptionPane.showMessageDialog(
                    this,
                    "Error: " + e.getMessage()
                );

            }
        }
    }
}
