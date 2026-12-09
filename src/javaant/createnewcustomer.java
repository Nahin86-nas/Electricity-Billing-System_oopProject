
package javaant;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.*;


public class createnewcustomer extends JPanel implements ActionListener{
    
    JTextField Customer_name_txt, address_txt, city_txt, state_txt, email_txt, phone_txt;
    JButton next;
    JPanel createcustomer_1, createcustomer_2;
    Choice meterlocation_txt, metertype_txt, billtype_txt;
    JButton create, back;
    JLabel meter_no_label;
    
    createnewcustomer(){
        
        
// main panel / main screen 

        setLayout(null);
        setBounds(0,0, 1300, 800);
        setBackground(Color.WHITE);
        setVisible(true);
        
        
        
        
// sub panel / first screen        
   
        createcustomer_1 = new JPanel();
        createcustomer_1.setLayout(null);
        createcustomer_1.setBackground(Color.WHITE);
        JLabel text_1 = new JLabel("Create Customer");
        text_1.setLayout(null);
        text_1.setBounds(550, 70, 200, 50);
        text_1.setFont(new Font("Arial", Font.BOLD, 20));
        createcustomer_1.add(text_1);
        createcustomer_1.setBounds(0, 0, 1300, 800);
        createcustomer_1.setVisible(true);
        add(createcustomer_1);
        
// customer name text
        
        JLabel Customer_name = new JLabel("Customer Name");
        Customer_name.setBounds(400, 150, 130, 20);
        Customer_name.setFont(new Font("Arial", Font.PLAIN, 18));
        createcustomer_1.add(Customer_name);
        
// customer name input
        
        Customer_name_txt = new JTextField();
        Customer_name_txt.setBounds(570, 150, 250, 30);
        Customer_name_txt.setFont(new Font("Arial", Font.PLAIN, 16));
        createcustomer_1.add(Customer_name_txt);
        
// meter no text        
        
        JLabel meter_no = new JLabel("Meter No");
        meter_no.setBounds(400, 210, 130, 20);
        meter_no.setFont(new Font("Arial", Font.PLAIN, 18));
        createcustomer_1.add(meter_no);
        
// meter no input         
        
        meter_no_label = new JLabel("");
        meter_no_label.setBounds(570, 210, 250, 30);
        meter_no_label.setFont(new Font("Arial", Font.PLAIN, 18));
        meter_no_label.setBackground(Color.GRAY);
        createcustomer_1.add(meter_no_label);
        
// auto generating meter no and iunsert input field
        
        Random ran = new Random();
        Long numbers = ran.nextLong() % 1000000;
        meter_no_label.setText("" + Math.abs(numbers));
        
// address text        
        
        JLabel address = new JLabel("Address");
        address.setBounds(400, 270, 130, 20);
        address.setFont(new Font("Arial", Font.PLAIN, 18));
        createcustomer_1.add(address);
        
// address text input
        
        address_txt = new JTextField();
        address_txt.setBounds(570, 270, 250, 30);
        address_txt.setFont(new Font("Arial", Font.PLAIN, 16));
        createcustomer_1.add(address_txt);
        
// city text
        
        JLabel city = new JLabel("City");
        city.setBounds(400, 330, 130, 20);
        city.setFont(new Font("Arial", Font.PLAIN, 18));
        createcustomer_1.add(city);
        
// city text input
        
        city_txt = new JTextField();
        city_txt.setBounds(570, 330, 250, 30);
        city_txt.setFont(new Font("Arial", Font.PLAIN, 16));
        createcustomer_1.add(city_txt);
        
// state text 
        
        JLabel state = new JLabel("State");
        state.setBounds(400, 390, 130, 20);
        state.setFont(new Font("Arial", Font.PLAIN, 18));
        createcustomer_1.add(state);
        
// state text input
        
        state_txt = new JTextField();
        state_txt.setBounds(570, 390, 250, 30);
        state_txt.setFont(new Font("Arial", Font.PLAIN, 16));
        createcustomer_1.add(state_txt);
        
// email text 
        
        JLabel email = new JLabel("Email");
        email.setBounds(400, 450, 130, 20);
        email.setFont(new Font("Arial", Font.PLAIN, 18));
        createcustomer_1.add(email);
        
// email input 
        
        email_txt = new JTextField();
        email_txt.setBounds(570, 450, 250, 30);
        email_txt.setFont(new Font("Arial", Font.PLAIN, 16));
        createcustomer_1.add(email_txt);
        
// phone no text
        
        JLabel phone = new JLabel("Phone No");
        phone.setBounds(400, 510, 130, 20);
        phone.setFont(new Font("Arial", Font.PLAIN, 18));
        createcustomer_1.add(phone);
        
// phone no input
        
        phone_txt = new JTextField();
        phone_txt.setBounds(570, 510, 250, 30);
        phone_txt.setFont(new Font("Arial", Font.PLAIN, 16));
        createcustomer_1.add(phone_txt);
        
// continue button for move second screen        

        next = new JButton("Continue");
        next.setBounds(550, 600, 130, 40);
        next.setBackground(Color.BLACK);
        next.setBorder(null);
        next.setFocusable(false);
        next.setFont(new Font("Arial", Font.BOLD, 16));
        next.setForeground(Color.WHITE);
        next.addActionListener((ActionListener) this);
        createcustomer_1.add(next);
        



        
// second screen 

        createcustomer_2 = new JPanel();
        createcustomer_2.setLayout(null);
        createcustomer_2.setBackground(Color.WHITE);
        JLabel text_2 = new JLabel("Meter Information");
        text_2.setLayout(null);
        text_2.setBounds(550, 70, 200, 50);
        text_2.setFont(new Font("Arial", Font.BOLD, 20));
        createcustomer_2.add(text_2);
        createcustomer_2.setBounds(0, 0, 1300, 800);
        createcustomer_2.setVisible(false);
        add(createcustomer_2);
        
        
// meter no which get from first screen
        
        JLabel meterno = new JLabel("Meter No");
        meterno.setBounds(400, 150, 130, 20);
        meterno.setFont(new Font("Arial", Font.PLAIN, 18));
        createcustomer_2.add(meterno);
        
// insert meter no
        
        JLabel meter_no_label_1 = new JLabel("");
        meter_no_label_1.setBounds(570, 150, 250, 30);
        meter_no_label_1.setFont(new Font("Arial", Font.PLAIN, 18));
        meter_no_label_1.setBackground(Color.GRAY);
        createcustomer_2.add(meter_no_label_1);
        
        meter_no_label_1.setText("" + Math.abs(numbers));
        
        
// meter location text 
        
        JLabel meterlocation = new JLabel("Meter Location");
        meterlocation.setBounds(400, 210, 130, 20);
        meterlocation.setFont(new Font("Arial", Font.PLAIN, 18));
        createcustomer_2.add(meterlocation);
        
        
// meter location input 
        
        meterlocation_txt = new Choice();
        meterlocation_txt.add("Outside Dhaka");
        meterlocation_txt.add("Inside Dhaka");
        meterlocation_txt.setBounds(570, 210, 250, 40);
        createcustomer_2.add(meterlocation_txt);
   
// meter type text 
        
        JLabel metertype = new JLabel("Meter Type");
        metertype.setBounds(400, 270, 130, 20);
        metertype.setFont(new Font("Arial", Font.PLAIN, 18));
        createcustomer_2.add(metertype);
        
// meter type input
        
        metertype_txt = new Choice();
        metertype_txt.add("Electric");
        metertype_txt.add("Solar");
        metertype_txt.add("Smart");
        metertype_txt.setBounds(570, 270, 250, 40);
        createcustomer_2.add(metertype_txt);
        
// bill type text
        
        JLabel billtype = new JLabel("Bill Type");
        billtype.setBounds(400, 330, 130, 20);
        billtype.setFont(new Font("Arial", Font.PLAIN, 18));
        createcustomer_2.add(billtype);
        
// bill type input
        
        billtype_txt = new Choice();
        billtype_txt.add("Normal");
        billtype_txt.add("Industrial");
        billtype_txt.setBounds(570, 330, 250, 40);
        createcustomer_2.add(billtype_txt);
        
// days text        
        
        JLabel days = new JLabel("Days");
        days.setBounds(400, 390, 130, 20);
        days.setFont(new Font("Arial", Font.PLAIN, 18));
        createcustomer_2.add(days);
        
        JLabel thirty = new JLabel("30 Days");
        thirty.setBounds(570, 390, 130, 20);
        thirty.setFont(new Font("Arial", Font.BOLD, 18));
        createcustomer_2.add(thirty);
        
        
// create button
        
        create = new JButton("Create");
        create.setBounds(650, 600, 130, 40);
        create.setBackground(Color.BLACK);
        create.setBorder(null);
        create.setFocusable(false);
        create.setFont(new Font("Arial", Font.BOLD, 16));
        create.setForeground(Color.WHITE);
        create.addActionListener((ActionListener) this);
        createcustomer_2.add(create);
        
// back button to move first screen
        
        back = new JButton("Back");
        back.setBounds(450, 600, 130, 40);
        back.setBackground(Color.BLACK);
        back.setBorder(null);
        back.setFocusable(false);
        back.setFont(new Font("Arial", Font.BOLD, 16));
        back.setForeground(Color.WHITE);
        back.addActionListener((ActionListener) this);
        createcustomer_2.add(back);
    }      

// create button functionality 
    
    public void actionPerformed(ActionEvent ae){
        if (ae.getSource() == next){
            createcustomer_1.setVisible(false);
            createcustomer_2.setVisible(true);
    }
        else if (ae.getSource() == back){
            createcustomer_2.setVisible(false);
            createcustomer_1.setVisible(true);
            
        }
        else if (ae.getSource() == create){
            // ENCAPSULATION: Form-er value gulo Customer object-er setter diye store kora hocche.
            Customer customer = new Customer();
            customer.setCustomerName(Customer_name_txt.getText());
            customer.setMeterNumber(meter_no_label.getText());
            customer.setAddress(address_txt.getText());
            customer.setCity(city_txt.getText());
            customer.setState(state_txt.getText());
            customer.setEmail(email_txt.getText());
            customer.setPhoneNumber(phone_txt.getText());
            customer.setMeterLocation(meterlocation_txt.getSelectedItem());
            customer.setMeterType(metertype_txt.getSelectedItem());
            customer.setBillType(billtype_txt.getSelectedItem());

            // ENCAPSULATION: Database query-te direct form value na niye getter use kora hocche.
            String customer_type = "Customer";
            
            try{
                server c = new server();
                String query_1 = "insert into customer values('"+customer.getCustomerName()+"', '"+customer.getMeterNumber()+"', '"+customer.getAddress()+"', '"+customer.getCity()+"', '"+customer.getState()+"', '"+customer.getEmail()+"', '"+customer.getPhoneNumber()+"', '"+customer.getMeterLocation()+"', '"+customer.getMeterType()+"', '"+customer.getBillType()+"')";
                String query_2 = "insert into login values ('"+customer_type+"', '"+customer.getMeterNumber()+"', '', '"+customer.getCustomerName()+"', '')";
            
                c.s.executeUpdate(query_1);
                c.s.executeUpdate(query_2);
                
                JOptionPane.showMessageDialog(null, "Customer added successfully");
                setFocusable(false);
                
                // Go back to first screen
                createcustomer_2.setVisible(false);
                createcustomer_1.setVisible(true);

                // Clear all input fields
                Customer_name_txt.setText("");
                address_txt.setText("");
                city_txt.setText("");
                state_txt.setText("");
                email_txt.setText("");
                phone_txt.setText("");

                // Generate new meter number
                Random ran = new Random();
                long numbers = Math.abs(ran.nextLong() % 1000000);

                meter_no_label.setText("" + numbers);
                
            } catch (Exception e){
                e.printStackTrace();
            }
        }
    }

    
    public static void main(String[]args){
    new createnewcustomer();
    
}
}