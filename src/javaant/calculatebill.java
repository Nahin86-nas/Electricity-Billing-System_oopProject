
package javaant;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.*;

public class calculatebill extends JPanel implements ActionListener{
    
    Choice meterno_txt, month_txt;
    JLabel name_txt, address_txt;
    JTextField unitcon_txt;
    JButton cancel, create;
    
    calculatebill(){
        setLayout(null);
        setBounds(0,0, 1300, 800);
        setBackground(Color.WHITE);
        setVisible(true);
        
        JLabel text_1 = new JLabel("Calculate Electricity Bill");
        text_1.setLayout(null);
        text_1.setBounds(500, 70, 300, 50);
        text_1.setFont(new Font("Arial", Font.BOLD, 20));
        add(text_1);
        
        JLabel meterno = new JLabel("Meter No");
        meterno.setBounds(400, 170, 130, 20);
        meterno.setFont(new Font("Arial", Font.PLAIN, 18));
        add(meterno);
        
        meterno_txt = new Choice();
        try{
            server c = new server();
            ResultSet rs = c.s.executeQuery("select * from customer");
            while(rs.next()){
                meterno_txt.add(rs.getString("meter_no"));
            }
        }
        catch(Exception e ){
            e.printStackTrace();
        }
        
        meterno_txt.addItemListener(new ItemListener(){
            public void itemStateChanged(ItemEvent ie){
                try{
                    server c = new server();

                    ResultSet rs = c.s.executeQuery(
                        "select * from customer where meter_no = '"+meterno_txt.getSelectedItem()+"'"
                    );

                    if(rs.next()){
                        name_txt.setText(rs.getString("name"));
                        address_txt.setText(rs.getString("address"));
                    }

                }catch(Exception e){
                    e.printStackTrace();
                }
            }
        });
        meterno_txt.setBounds(570, 170, 250, 40);
        add(meterno_txt);
        
        JLabel name = new JLabel("Name");
        name.setBounds(400, 230, 130, 20);
        name.setFont(new Font("Arial", Font.PLAIN, 18));
        add(name);
        
        name_txt = new JLabel();
        name_txt.setBounds(570, 230, 130, 20);
        name_txt.setFont(new Font("Arial", Font.PLAIN, 18));
        add(name_txt);
        
        JLabel address = new JLabel("Address");
        address.setBounds(400, 290, 130, 20);
        address.setFont(new Font("Arial", Font.PLAIN, 18));
        add(address);
        
        address_txt = new JLabel();
        address_txt.setBounds(570, 290, 130, 20);
        address_txt.setFont(new Font("Arial", Font.PLAIN, 18));
        add(address_txt);
        
        try{
            server c = new server();
            ResultSet rs = c.s.executeQuery("select * from customer where meter_no = '"+meterno_txt.getSelectedItem()+"'");
            if(rs.next()){
            name_txt.setText(rs.getString("name"));
            address_txt.setText(rs.getString("address"));
            }
        }catch(Exception e){
            e.printStackTrace();
        }
        
        JLabel unitcon = new JLabel("Unit Consumed");
        unitcon.setBounds(400, 350, 130, 20);
        unitcon.setFont(new Font("Arial", Font.PLAIN, 18));
        add(unitcon);
        
        unitcon_txt = new JTextField();
        unitcon_txt.setBounds(570, 350, 250, 30);
        unitcon_txt.setFont(new Font("Arial", Font.PLAIN, 16));
        add(unitcon_txt);
        
        JLabel month = new JLabel("Month");
        month.setBounds(400, 410, 130, 20);
        month.setFont(new Font("Arial", Font.PLAIN, 18));
        add(month);
        
        month_txt = new Choice();
        month_txt.add("January");
        month_txt.add("February");
        month_txt.add("March");
        month_txt.add("April");
        month_txt.add("May");
        month_txt.add("June");
        month_txt.add("July");
        month_txt.add("August");
        month_txt.add("September");
        month_txt.add("October");
        month_txt.add("November");
        month_txt.add("December");
        month_txt.setBounds(570, 410, 200, 40);
        add(month_txt);
        
        
        create = new JButton("Create");
        create.setBounds(550, 500, 130, 40);
        create.setBackground(Color.BLACK);
        create.setForeground(Color.WHITE);
        create.setBorder(null);
        create.setFocusable(false);
        create.setFont(new Font("Arial", Font.BOLD, 16));
        create.addActionListener((ActionListener) this);
        add(create);
        
        
        
        
        
    
}
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == create){
            String meterno = meterno_txt.getSelectedItem();
            String unitcon = unitcon_txt.getText();
            String month = month_txt.getSelectedItem();
            
            int unit_consumed = Integer.parseInt(unitcon);

            int total_bill;

            try {
                // ABSTRACTION:
                // Abstract class-er reference diye subclass-er object create kora hocche.
                // Actual bill calculation ElectricityBill class-er moddhe hocche.
                Bill billCalculator = new ElectricityBill();
                total_bill = billCalculator.calculateTotalBill(unit_consumed);

            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(this, "Bill calculation failed: " + e.getMessage());
                return;
            }

            // ABSTRACTION: Subclass theke paoa final bill amount database-e save hocche.
            String query2 = "insert into bill values('"+meterno+"', '"+month+"', '"+unitcon+"', '"+total_bill+"', 'not paid')";
            try{
                server c = new server();
                c.s.executeUpdate(query2);
                
                
                JOptionPane.showMessageDialog(null, "Bill updated successfully");
                setFocusable(false);
                unitcon_txt.setText("");
            }
            catch(Exception e){
                e.printStackTrace();
            }
        }
        
        else if (ae.getSource() == cancel){
            
        }
}
    public static void main(String[]args){
    new calculatebill();
    
}
}
