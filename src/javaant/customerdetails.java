
package javaant;

import java.awt.*;
import javax.swing.*;
import java.sql.*;
import net.proteanit.sql.DbUtils;
import java.awt.event.*;

public class customerdetails extends JPanel implements ActionListener {

    JTable table;
    JButton print;

    customerdetails() {

        setLayout(null);
        setBounds(0, 0, 1300, 800);
        setBackground(Color.WHITE);
        setVisible(true);

        table = new JTable();

        try {
            server c = new server();
            ResultSet rs = c.s.executeQuery("select * from customer");

            table.setModel(DbUtils.resultSetToTableModel(rs));

        } catch (Exception e) {
            e.printStackTrace();
        }

        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(50, 50, 1200, 650);
        add(sp);

        print = new JButton("Print");
        print.setBackground(Color.BLACK);
        print.setForeground(Color.WHITE);
        print.setFocusable(false);
        print.setBounds(550, 720, 150, 40);
        print.addActionListener(this);
        add(print);

    }

    public void actionPerformed(ActionEvent ae) {

        try {
            table.print();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new customerdetails();
    }
}
