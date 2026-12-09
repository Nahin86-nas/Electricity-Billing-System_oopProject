
package javaant;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import net.proteanit.sql.DbUtils;

public class billdetails extends JPanel{

    billdetails(String meter) {
        
        // Main Panel Design

        setLayout(null);
        setBounds(0, 0, 1300, 800);
        setBackground(Color.WHITE);
        setVisible(true);
        
        JTable table = new JTable();
        
        try {
            server c = new server();
            String query = "select * from bill where meter_no = '"+meter+"'";
            ResultSet rs = c.s.executeQuery(query);
            
            table.setModel(DbUtils.resultSetToTableModel(rs));
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(300, 60, 700, 650);
        add(sp);
        
        setVisible(true);
    }

    public static void main(String[] args) {
        new billdetails("");
    }
}