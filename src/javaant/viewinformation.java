
package javaant;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class viewinformation extends JPanel{

    JButton cancel;

    viewinformation(String meter) {

        // Main Panel Design

        setLayout(null);
        setBounds(0, 0, 1300, 800);
        setBackground(Color.WHITE);
        setVisible(true);


        // Heading

        JLabel heading = new JLabel("VIEW CUSTOMER INFORMATION");
        heading.setBounds(450, 70, 500, 50);
        heading.setFont(new Font("Arial", Font.BOLD, 20));
        add(heading);


        // Name

        JLabel name = new JLabel("Name");
        name.setBounds(350, 160, 130, 20);
        name.setFont(new Font("Arial", Font.PLAIN, 18));
        add(name);

        JLabel name_txt = new JLabel("");
        name_txt.setBounds(520, 160, 250, 30);
        name_txt.setFont(new Font("Arial", Font.PLAIN, 17));
        add(name_txt);


        // Meter Number

        JLabel meternumber = new JLabel("Meter Number");
        meternumber.setBounds(350, 220, 130, 20);
        meternumber.setFont(new Font("Arial", Font.PLAIN, 18));
        add(meternumber);

        JLabel meternumber_txt = new JLabel("");
        meternumber_txt.setBounds(520, 220, 250, 30);
        meternumber_txt.setFont(new Font("Arial", Font.PLAIN, 17));
        add(meternumber_txt);


        // Address

        JLabel address = new JLabel("Address");
        address.setBounds(350, 280, 130, 20);
        address.setFont(new Font("Arial", Font.PLAIN, 18));
        add(address);

        JLabel address_txt = new JLabel("");
        address_txt.setBounds(520, 280, 250, 30);
        address_txt.setFont(new Font("Arial", Font.PLAIN, 17));
        add(address_txt);


        // City

        JLabel city = new JLabel("City");
        city.setBounds(350, 340, 130, 20);
        city.setFont(new Font("Arial", Font.PLAIN, 18));
        add(city);

        JLabel city_txt = new JLabel("");
        city_txt.setBounds(520, 340, 250, 30);
        city_txt.setFont(new Font("Arial", Font.PLAIN, 17));
        add(city_txt);


        // State

        JLabel state = new JLabel("State");
        state.setBounds(350, 400, 130, 20);
        state.setFont(new Font("Arial", Font.PLAIN, 18));
        add(state);

        JLabel state_txt = new JLabel("");
        state_txt.setBounds(520, 400, 250, 30);
        state_txt.setFont(new Font("Arial", Font.PLAIN, 17));
        add(state_txt);


        // Email

        JLabel email = new JLabel("Email");
        email.setBounds(350, 460, 130, 20);
        email.setFont(new Font("Arial", Font.PLAIN, 18));
        add(email);

        JLabel email_txt = new JLabel("");
        email_txt.setBounds(520, 460, 350, 30);
        email_txt.setFont(new Font("Arial", Font.PLAIN, 17));
        add(email_txt);


        // Phone

        JLabel phone = new JLabel("Phone");
        phone.setBounds(350, 520, 130, 20);
        phone.setFont(new Font("Arial", Font.PLAIN, 18));
        add(phone);

        JLabel phone_txt = new JLabel("");
        phone_txt.setBounds(520, 520, 250, 30);
        phone_txt.setFont(new Font("Arial", Font.PLAIN, 17));
        add(phone_txt);


        // Database Connection

        try {

            server c = new server();

            ResultSet rs = c.s.executeQuery(
                "select * from customer where meter_no = '"+meter+"'"
            );

            while(rs.next()) {

                // ENCAPSULATION: Database theke paoa data Customer object-er setter diye rakha hocche.
                Customer customer = new Customer();
                customer.setCustomerName(rs.getString("name"));
                customer.setAddress(rs.getString("address"));
                customer.setCity(rs.getString("city"));
                customer.setState(rs.getString("state"));
                customer.setEmail(rs.getString("email"));
                customer.setPhoneNumber(rs.getString("phn_no"));
                customer.setMeterNumber(rs.getString("meter_no"));

                // ENCAPSULATION: JLabel-e information show korar somoy getter use hocche.
                name_txt.setText(customer.getCustomerName());
                address_txt.setText(customer.getAddress());
                city_txt.setText(customer.getCity());
                state_txt.setText(customer.getState());
                email_txt.setText(customer.getEmail());
                phone_txt.setText(customer.getPhoneNumber());
                meternumber_txt.setText(customer.getMeterNumber());

            }

        } catch (Exception e) {

            e.printStackTrace();

        }



    }


    // Main Method

    public static void main(String[] args) {

        new viewinformation("");

    }

}
