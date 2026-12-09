
package javaant;


import java.awt.*;
import javax.swing.*;
import java.sql.*;
import net.proteanit.sql.DbUtils;
import java.awt.event.*;

public class depositedetails extends JPanel implements ActionListener{

    Choice meternumber_txt, month_txt;
    JTable table;
    JButton search, print;
    
    depositedetails(){
        
        setLayout(null);
        setBounds(0, 0, 1300, 800);
        setBackground(Color.WHITE);
        setVisible(true);
//        setBorder(BorderFactory.createLineBorder(Color.BLACK, 3));
       
        
        JLabel searchby = new JLabel("Search By Meter Number");
        searchby.setBounds(320, 20, 150, 20);
        add(searchby);
        
        meternumber_txt = new Choice();
        meternumber_txt.setBounds(480, 20, 150, 20);
        add(meternumber_txt);
        
        try {
            server c  = new server();
            ResultSet rs = c.s.executeQuery("select * from customer");
            while(rs.next()) {
                meternumber_txt.add(rs.getString("meter_no"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        JLabel month = new JLabel("Search By Month");
        month.setBounds(700, 20, 100, 20);
        add(month);
        
        month_txt = new Choice();
        month_txt.setBounds(820, 20, 150, 20);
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
        add(month_txt);
        
        table = new JTable();
        
        try {
            server c = new server();
            ResultSet rs = c.s.executeQuery("select * from bill");
            
            table.setModel(DbUtils.resultSetToTableModel(rs));
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(300, 100, 700, 600);
        add(sp);
        
        search = new JButton("Search");
        search.setBackground(Color.BLACK);
        search.setForeground(Color.WHITE);
        search.setFocusable(false);
        search.setBounds(320, 70, 80, 20);
        search.addActionListener(this);
        add(search);
        
        print = new JButton("Print");
        print.setBackground(Color.BLACK);
        print.setForeground(Color.WHITE);
        print.setFocusable(false);
        print.setBounds(420, 70, 80, 20);
        print.addActionListener(this);
        add(print);
        
        
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == search) {
            String query = "select * from bill where meter_no = '"+meternumber_txt.getSelectedItem()+"' and month = '"+month_txt.getSelectedItem()+"'";
            
            try {
                server c = new server();
                ResultSet rs = c.s.executeQuery(query);
                table.setModel(DbUtils.resultSetToTableModel(rs));
            } catch (Exception e) {
                
            }
        } else  {
            try {
                table.print();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        new depositedetails();
    }
}
