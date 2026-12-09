
package javaant;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class paymentmethod extends JPanel implements ActionListener {

    String meter, month;

    JComboBox<String> paymentoption;

    JTextField cardholder_txt, cardnumber_txt, expiry_txt;
    JTextField bkashnumber_txt;

    JPanel card_panel, bkash_panel;

    JButton pay;

    paymentmethod(String meter, String month) {

        this.meter = meter;
        this.month = month;

        // Main Panel

        setLayout(null);
        setBounds(0, 0, 1300, 800);
        setBackground(Color.WHITE);


        // Heading

        JLabel heading = new JLabel("PAYMENT METHOD");
        heading.setFont(new Font("Arial", Font.BOLD, 22));
        heading.setBounds(520, 55, 350, 40);
        add(heading);


        // Payment Option

        JLabel lbloption = new JLabel("Payment Option");
        lbloption.setFont(new Font("Arial", Font.PLAIN, 16));
        lbloption.setBounds(350, 150, 180, 25);
        add(lbloption);

        paymentoption = new JComboBox<>();

        paymentoption.addItem("Card");
        paymentoption.addItem("bKash");

        paymentoption.setFont(new Font("Arial", Font.PLAIN, 15));
        paymentoption.setBounds(550, 145, 250, 35);
        add(paymentoption);


        // Card Panel

        card_panel = new JPanel();
        card_panel.setLayout(null);
        card_panel.setBackground(Color.WHITE);
        card_panel.setBounds(300, 210, 700, 280);
        add(card_panel);


        // Card Holder Name

        JLabel cardholder = new JLabel("Card Holder Name");
        cardholder.setFont(new Font("Arial", Font.PLAIN, 16));
        cardholder.setBounds(50, 20, 180, 25);
        card_panel.add(cardholder);

        cardholder_txt = new JTextField();
        cardholder_txt.setBounds(250, 20, 250, 30);
        cardholder_txt.setFont(new Font("Arial", Font.PLAIN, 16));
        card_panel.add(cardholder_txt);


        // Card Number (Last 4 digits for demo)

        JLabel cardnumber = new JLabel("Card Number");
        cardnumber.setFont(new Font("Arial", Font.PLAIN, 16));
        cardnumber.setBounds(50, 80, 180, 25);
        card_panel.add(cardnumber);

        cardnumber_txt = new JTextField();
        cardnumber_txt.setBounds(250, 80, 250, 30);
        cardnumber_txt.setFont(new Font("Arial", Font.PLAIN, 16));
        card_panel.add(cardnumber_txt);


        // Expiry Date

        JLabel expiry = new JLabel("MM/YY");
        expiry.setFont(new Font("Arial", Font.PLAIN, 16));
        expiry.setBounds(50, 140, 180, 25);
        card_panel.add(expiry);

        expiry_txt = new JTextField();
        expiry_txt.setBounds(250, 140, 250, 30);
        expiry_txt.setFont(new Font("Arial", Font.PLAIN, 16));
        card_panel.add(expiry_txt);


        // bKash Panel

        bkash_panel = new JPanel();
        bkash_panel.setLayout(null);
        bkash_panel.setBackground(Color.WHITE);
        bkash_panel.setBounds(300, 210, 700, 280);
        bkash_panel.setVisible(false);
        add(bkash_panel);


        // bKash Account Number

        JLabel bkashnumber = new JLabel("bKash Account Number");
        bkashnumber.setFont(new Font("Arial", Font.PLAIN, 16));
        bkashnumber.setBounds(50, 50, 200, 25);
        bkash_panel.add(bkashnumber);

        bkashnumber_txt = new JTextField();
        bkashnumber_txt.setBounds(250, 50, 250, 30);
        bkashnumber_txt.setFont(new Font("Arial", Font.PLAIN, 16));
        bkash_panel.add(bkashnumber_txt);
        
        
        // Security Code

        JLabel securitycode = new JLabel("Security Code");
        securitycode.setFont(new Font("Arial", Font.PLAIN, 16));
        securitycode.setBounds(50, 110, 200, 25);
        bkash_panel.add(securitycode);

        JTextField securitycode_txt = new JTextField();
        securitycode_txt.setBounds(250, 110, 250, 30);
        securitycode_txt.setFont(new Font("Arial", Font.PLAIN, 16));
        bkash_panel.add(securitycode_txt);


        // PIN Number

        JLabel pinnumber = new JLabel("PIN Number");
        pinnumber.setFont(new Font("Arial", Font.PLAIN, 16));
        pinnumber.setBounds(50, 170, 200, 25);
        bkash_panel.add(pinnumber);

        JPasswordField pinnumber_txt = new JPasswordField();
        pinnumber_txt.setBounds(250, 170, 250, 30);
        pinnumber_txt.setFont(new Font("Arial", Font.PLAIN, 16));
        bkash_panel.add(pinnumber_txt);


        // Payment Option Change

        paymentoption.addActionListener(e -> {

            if (paymentoption.getSelectedItem().equals("Card")) {

                card_panel.setVisible(true);
                bkash_panel.setVisible(false);

            } else {

                card_panel.setVisible(false);
                bkash_panel.setVisible(true);
            }

        });


        // Pay Button

        pay = new JButton("Pay");
        pay.setBounds(550, 550, 150, 40);
        pay.setBackground(Color.BLACK);
        pay.setForeground(Color.WHITE);
        pay.setFont(new Font("Arial", Font.BOLD, 16));
        pay.setBorder(null);
        pay.setFocusable(false);
        pay.addActionListener(this);
        add(pay);

        setVisible(true);
    }


    // Pay Button Functionality

    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == pay) {

            try {

                // POLYMORPHISM:
                // Parent class-er reference diye selected payment-er child object rakha hocche.
                Payment selectedPayment;

                if (paymentoption.getSelectedItem().equals("Card")) {
                    selectedPayment = new CardPayment();
                } else {
                    selectedPayment = new BkashPayment();
                }

                // Runtime-e object-er type onujayi alada processPayment() execute hobe.
                String result = selectedPayment.processPayment(meter, month);

                JOptionPane.showMessageDialog(this, result);

                // Bill successfully Paid holei previous screen-e fire jabe.
                if (result.toLowerCase().contains("successfully")) {
                    JOptionPane.showMessageDialog(this, "Payment Successful! You can pay another bill.");

                    Container parent = getParent();

                    parent.removeAll();

                    // Create a fresh Pay Bill screen
                    paybill pb = new paybill(meter);

                    pb.setBounds(0, 0, 1300, 800);

                    parent.add(pb);

                    parent.revalidate();
                    parent.repaint();
                }

            } catch (Exception e) {

                e.printStackTrace();
                JOptionPane.showMessageDialog(this, "Payment could not be completed.");

            }
        }
    }
}
