
package javaant;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.awt.event.*;

public class paybill extends JPanel implements ActionListener {

    Choice cmonth;
    JButton next, back;
    String meter;

    JLabel meternumber, labelname, labelunits;
    JLabel labeltotalbill, labelstatus;

    paybill(String meter) {

        this.meter = meter;

        // Main Panel

        setLayout(null);
        setBounds(0, 0, 1300, 800);
        setBackground(Color.WHITE);


        // Heading

        JLabel heading = new JLabel("PAY ELECTRICITY BILL");
        heading.setFont(new Font("Arial", Font.BOLD, 22));
        heading.setBounds(520, 55, 350, 40);
        add(heading);


        // Meter Number

        JLabel lblmeternumber = new JLabel("Meter Number");
        lblmeternumber.setBounds(350, 150, 150, 25);
        lblmeternumber.setFont(new Font("Arial", Font.PLAIN, 16));
        add(lblmeternumber);

        meternumber = new JLabel("");
        meternumber.setFont(new Font("Arial", Font.BOLD, 16));
        meternumber.setBounds(550, 150, 200, 25);
        add(meternumber);


        // Name

        JLabel lblname = new JLabel("Name");
        lblname.setBounds(350, 210, 150, 25);
        lblname.setFont(new Font("Arial", Font.PLAIN, 16));
        add(lblname);

        labelname = new JLabel("");
        labelname.setFont(new Font("Arial", Font.BOLD, 16));
        labelname.setBounds(550, 210, 200, 25);
        add(labelname);


        // Month

        JLabel lblmonth = new JLabel("Month");
        lblmonth.setBounds(350, 270, 150, 25);
        lblmonth.setFont(new Font("Arial", Font.PLAIN, 16));
        add(lblmonth);

        cmonth = new Choice();
        cmonth.setBounds(550, 270, 200, 25);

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

        add(cmonth);


        // Units

        JLabel lblunits = new JLabel("Units");
        lblunits.setBounds(350, 330, 150, 25);
        lblunits.setFont(new Font("Arial", Font.PLAIN, 16));
        add(lblunits);

        labelunits = new JLabel("");
        labelunits.setFont(new Font("Arial", Font.BOLD, 16));
        labelunits.setBounds(550, 330, 200, 25);
        add(labelunits);


        // Total Bill

        JLabel lbltotalbill = new JLabel("Total Bill");
        lbltotalbill.setBounds(350, 390, 150, 25);
        lbltotalbill.setFont(new Font("Arial", Font.PLAIN, 16));
        add(lbltotalbill);

        labeltotalbill = new JLabel("");
        labeltotalbill.setFont(new Font("Arial", Font.BOLD, 16));
        labeltotalbill.setBounds(550, 390, 200, 25);
        add(labeltotalbill);


        // Status

        JLabel lblstatus = new JLabel("Status");
        lblstatus.setBounds(350, 450, 150, 25);
        lblstatus.setFont(new Font("Arial", Font.PLAIN, 16));
        add(lblstatus);

        labelstatus = new JLabel("");
        labelstatus.setFont(new Font("Arial", Font.BOLD, 16));
        labelstatus.setBounds(550, 450, 200, 25);
        labelstatus.setForeground(Color.RED);
        add(labelstatus);


        // Database

        try {

            server c = new server();

            ResultSet rs = c.s.executeQuery(
                "select * from customer where meter_no = '"+meter+"'"
            );

            while(rs.next()) {
                meternumber.setText(meter);
                labelname.setText(rs.getString("name"));
            }

            rs = c.s.executeQuery(
                "select * from bill where meter_no = '"+meter+"' AND month = 'January'"
            );

            while(rs.next()) {
                labelunits.setText(rs.getString("units"));
                labeltotalbill.setText(rs.getString("total_bill"));
                labelstatus.setText(rs.getString("bill_status"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }


        // Month Change

        cmonth.addItemListener(new ItemListener() {

            @Override
            public void itemStateChanged(ItemEvent ae) {

                try {

                    labelunits.setText("");
                    labeltotalbill.setText("");
                    labelstatus.setText("");

                    server c = new server();

                    ResultSet rs = c.s.executeQuery(
                        "select * from bill where meter_no = '"+meter+"' AND month = '"+cmonth.getSelectedItem()+"'"
                    );

                    while(rs.next()) {
                        labelunits.setText(rs.getString("units"));
                        labeltotalbill.setText(rs.getString("total_bill"));
                        labelstatus.setText(rs.getString("bill_status"));
                    }

                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });


        // Pay Button

        next = new JButton("Next");
        next.setBackground(Color.BLACK);
        next.setForeground(Color.WHITE);
        next.setFont(new Font("Arial", Font.BOLD, 15));
        next.setBounds(550, 540, 100, 35);
        next.setFocusable(false);
        next.addActionListener(this);
        add(next);


//        // Back Button
//
//        back = new JButton("Back");
//        back.setBackground(Color.BLACK);
//        back.setForeground(Color.WHITE);
//        back.setFont(new Font("Arial", Font.BOLD, 15));
//        back.setBounds(580, 540, 100, 35);
//        back.setFocusable(false);
//        back.addActionListener(this);
//        add(back);
//

        setVisible(true);
    }


    // Button Functionality

    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == next) {
            Container parent = getParent();

            parent.removeAll();

            paymentmethod pm = new paymentmethod(
                meter,
                cmonth.getSelectedItem()
            );

            pm.setBounds(0, 0, 1300, 800);

            parent.add(pm);

            parent.revalidate();
            parent.repaint();


        } else {

            setVisible(false);
        }
    }
}
