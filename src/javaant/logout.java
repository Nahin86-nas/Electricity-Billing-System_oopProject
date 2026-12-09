
package javaant;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class logout extends JFrame implements ActionListener {

    JButton logout;

    logout() {

        setTitle("Logout");
        setSize(400, 250);
        setLocationRelativeTo(null);
        setLayout(null);
        setResizable(false);

        JLabel heading = new JLabel("Logout");
        heading.setFont(new Font("Arial", Font.BOLD, 25));
        heading.setBounds(155, 30, 150, 35);
        add(heading);

        logout = new JButton("Logout");
        logout.setFont(new Font("Arial", Font.BOLD, 16));
        logout.setBounds(110, 100, 160, 40);
//        logout.setBackground(Color.RED);
//        logout.setForeground(Color.WHITE);
        logout.setFocusPainted(false);
        logout.addActionListener(this);
        add(logout);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {

        int confirm = JOptionPane.showConfirmDialog(
            this,"Are you sure you want to logout?", "Logout Confirmation", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {

            for (Window window : Window.getWindows()) {
                window.dispose();
            }

            
            new logIn();

            

        }
    }

    public static void main(String[] args) {
        new logout();
    }
}
