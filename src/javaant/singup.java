
package javaant;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;


public class singup extends JFrame implements ActionListener{
    JButton Continue, Exit;
    Choice Loginas_txt;
    JTextField meterno_txt, username_txt, name_txt, password_txt;
    
    singup(){
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        setResizable(false);
        
        JLabel title = new JLabel("Create your Account");
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setBounds(250, 10, 200,30);
        add(title);
        
        
        JLabel loginas = new JLabel("Account Type");
        loginas.setBounds(70, 70, 120, 20);
        loginas.setFont(new Font("Arial", Font.PLAIN, 18));
        add(loginas);
        
        Loginas_txt = new Choice();
        Loginas_txt.add("Customer");
        Loginas_txt.add("Admin");
        Loginas_txt.setBounds(200, 70, 200, 20);
        add(Loginas_txt);
    
        
        
        JLabel meter_no = new JLabel("Meter No");
        meter_no.setBounds(70, 110, 120, 20);
        meter_no.setFont(new Font("Arial", Font.PLAIN, 18));
        add(meter_no);
        
        meterno_txt = new JTextField();
        meterno_txt.setBounds(200, 110, 200, 30);
        meterno_txt.setFont(new Font("Arial", Font.PLAIN, 16));
        add(meterno_txt);
        
        
        Loginas_txt.addItemListener(e -> {
            if (Loginas_txt.getSelectedItem().equals("Admin")) {
                meterno_txt.setEnabled(false);
                meterno_txt.setBackground(new Color(206, 208, 217));
                
            } else {
            meterno_txt.setEnabled(true);
            meterno_txt.setBackground(Color.WHITE);
            name_txt.setEditable(false);
            }
        });
        
        
        JLabel username = new JLabel("Username");
        username.setBounds(70, 150, 120, 20);
        username.setFont(new Font("Arial", Font.PLAIN, 18));
        add(username);
        
        username_txt = new JTextField();
        username_txt.setBounds(200, 150, 200, 30);
        username_txt.setFont(new Font("Arial", Font.PLAIN, 16));
        add(username_txt);
        
        
        JLabel name = new JLabel("Name");
        name.setBounds(70, 190, 120, 20);
        name.setFont(new Font("Arial", Font.PLAIN, 18));
        add(name);
        
        name_txt = new JTextField();
        name_txt.setBounds(200, 190, 200, 30);
        name_txt.setFont(new Font("Arial", Font.PLAIN, 16));
        add(name_txt);
        
        
         meterno_txt.addFocusListener(new FocusListener() {
            @Override
            public void focusGained(FocusEvent fe) {}
            
            @Override
            public void focusLost(FocusEvent fe) {
                try {
                    server c  = new server();
                    ResultSet rs = c.s.executeQuery("select * from login where meter_no = '"+meterno_txt.getText()+"'");
                    while(rs.next()) {
                        name_txt.setText(rs.getString("name"));
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
        
        JLabel password = new JLabel("Password");
        password.setBounds(70, 230, 120, 20);
        password.setFont(new Font("Arial", Font.PLAIN, 18));
        add(password);
        
        password_txt = new JTextField();
        password_txt.setBounds(200, 230, 200, 30);
        password_txt.setFont(new Font("Arial", Font.PLAIN, 16));
        add(password_txt);
        
        
        Continue = new JButton("Continue");
        Continue.setBounds(240, 290, 120, 25);
        Continue.setBackground(new Color(206, 208, 217));
        Continue.setBorder(null);
        Continue.setFocusable(false);
        Continue.setFont(new Font("Arial", Font.PLAIN, 16));
        Continue.addActionListener(this);
        add(Continue);
        
        Exit = new JButton("Back");
        Exit.setBounds(100, 290, 120, 25);
        Exit.setBackground(new Color(206, 208, 217));
        Exit.setBorder(null);
        Exit.setFocusable(false);
        Exit.setFont(new Font("Arial", Font.PLAIN, 16));
        Exit.addActionListener(this);
        add(Exit);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/icon/signupImage.png"));
        Image i2 = i1.getImage().getScaledInstance(250, 250, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(370,0, 350,350);
        add(image);
        
        
        setTitle("Sing up");
        setSize(700, 400);
        setLocationRelativeTo(null);
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource() == Continue){
            String sLoginas_txt = Loginas_txt.getSelectedItem();
            String smeterno_txt = meterno_txt.getText();
            String susername_txt = username_txt.getText();
            String sname_txt = name_txt.getText();
            String spassword_txt = password_txt.getText();
            
            try{
                server c = new server();
                String query = null;
                    if (sLoginas_txt.equals("Admin")){
                        query = "INSERT INTO login VALUES ('"+ sLoginas_txt + "', '"+ smeterno_txt + "', '"+ susername_txt + "', '"+ sname_txt + "', '"+ spassword_txt + "')";

                    }else {
                        query = "update login set username = '"+susername_txt+"', password = '"+spassword_txt+"', login_as = '"+sLoginas_txt+"' where meter_no = '"+smeterno_txt+"'";
                    }
                c.s.executeUpdate(query);
                
                JOptionPane.showMessageDialog(null, "Account created successfully");
                setFocusable(false);
                
                new logIn();
                setVisible(false);
                
            }catch(Exception e){
                e.printStackTrace();
                
            }
        }
        else if(ae.getSource() == Exit){
            setVisible(false);
            new logIn();
        }
    }
    
    public static void main(String[] args){
        new singup();
    }
}