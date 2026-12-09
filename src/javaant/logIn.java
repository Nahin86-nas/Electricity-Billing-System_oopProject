
package javaant;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class logIn extends JFrame implements ActionListener{
    JButton Login, Singup;
    JTextField username_txt,password_txt;
    Choice Loginas_txt;
    
    logIn(){
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        setResizable(false);
        
        JLabel username = new JLabel("Username");
        username.setBounds(330, 50, 100, 20);
        username.setFont(new Font("Arial", Font.PLAIN, 18));
        add(username);
        
        username_txt = new JTextField();
        username_txt.setBounds(430, 50, 200, 30);
        username_txt.setFont(new Font("Arial", Font.PLAIN, 16));
        add(username_txt);
        
        
        JLabel password = new JLabel("Password");
        password.setBounds(330, 100, 100, 20);
        password.setFont(new Font("Arial", Font.PLAIN, 18));
        add(password);
        
        password_txt = new JTextField();
        password_txt.setBounds(430, 100, 200, 30);
        password_txt.setFont(new Font("Arial", Font.PLAIN, 16));
        add(password_txt);
        
        
        
        JLabel loginas = new JLabel("Log in as");
        loginas.setBounds(330, 150, 100, 20);
        loginas.setFont(new Font("Arial", Font.PLAIN, 18));
        add(loginas);
        
        Loginas_txt = new Choice();
        Loginas_txt.add("Customer");
        Loginas_txt.add("Admin");
        Loginas_txt.setBounds(430, 150, 200, 20);
        add(Loginas_txt);
        
        
        Login = new JButton("Log in");
        Login.setBounds(400, 220, 150, 25);
        Login.setBackground(new Color(206, 208, 217));
        Login.setBorder(null);
        Login.setFocusable(false);
        Login.setFont(new Font("Arial", Font.PLAIN, 16));
        Login.addActionListener(this);
        add(Login);
        
        Singup = new JButton("Sing up");
        Singup.setBounds(400, 260, 150, 25);
        Singup.setBackground(new Color(206, 208, 217));
        Singup.setBorder(null);
        Singup.setFocusable(false);
        Singup.setFont(new Font("Arial", Font.PLAIN, 16));
        Singup.addActionListener(this);
        add(Singup);
        
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/icon/second.jpg"));
        Image i2 = i1.getImage().getScaledInstance(350, 350, Image.SCALE_SMOOTH);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0,0, 350,350);
        add(image);
        
        setTitle("Log in");
        setSize(700, 400);
        setLocationRelativeTo(null);
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource() == Login){
            String susername = username_txt.getText();
            String spassword = password_txt.getText();
            String sloginas = Loginas_txt.getSelectedItem();
            
            try{
                // INHERITANCE: Selected account type onujayi child class create hocche.
                Account account;

                if (sloginas.equals("Admin")) {
                    account = new AdminAccount(susername, spassword);
                } else {
                    account = new CustomerAccount(susername, spassword);
                }

                // Common authentication method parent Account class theke asche.
                if (account.authenticate(sloginas)) {
                    setVisible(false);
                    account.openDashboard();
                } else {
                    JOptionPane.showMessageDialog(null, "Invalid log in");
                    username_txt.setText("");
                    password_txt.setText("");
                }
            } catch(Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(this, "Database connection or login error: " + e.getMessage());
            }
        }
        else if(ae.getSource() == Singup){
            setVisible(false);
            new singup();
        }
    }
    
    public static void main(String[] args){
        new logIn();
    }
    
}