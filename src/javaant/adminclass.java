
package javaant;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;



public class adminclass extends JFrame implements ActionListener{
    JButton bt_addcustomer, bt_customerdetails, bt_depositedetails, bt_calculatebill, bt_addcustomer_1, avatar;
    JButton bt_credit;
    JPanel panel_dash_bg, panel_dash;
    JLabel text, dashboard_image_3;
    
    adminclass(){
        
// top panel design
        
        JPanel panel_top = new JPanel();
        panel_top.setLayout(null);
        panel_top.setBounds(100, 50, 1700, 100);
        panel_top.setBackground(Color.WHITE);
        panel_top.setVisible(true);
        add(panel_top);
        
        

// button panel design
        
        JPanel panel_button = new JPanel();
        panel_button.setLayout(null);
        panel_button.setBounds(100, 200, 350, 1000);
        panel_button.setBackground(null);
        panel_button.setVisible(true);
        add(panel_button);
        
        
// customer details button 
        
        bt_customerdetails = new JButton("Customer Details");
        bt_customerdetails.setLayout(null);
        bt_customerdetails.setBounds(0, 0, 350, 60);
        bt_customerdetails.setBackground(new Color(23, 59, 108));
        bt_customerdetails.setBorder(null);
        bt_customerdetails.setFocusable(false);
        bt_customerdetails.setFont(new Font("Arial", Font.BOLD, 22));
        bt_customerdetails.setForeground(Color.WHITE);
        panel_button.add(bt_customerdetails);
        bt_customerdetails.addActionListener(this);
        
        
// deposite details button 
        
        bt_depositedetails = new JButton("Billing Details");
        bt_depositedetails.setLayout(null);
        bt_depositedetails.setBounds(0, 75, 350, 60);
        bt_depositedetails.setBackground(new Color(23, 59, 108));
        bt_depositedetails.setBorder(null);
        bt_depositedetails.setFocusable(false);
        bt_depositedetails.setFont(new Font("Arial", Font.BOLD, 22));
        bt_depositedetails.setForeground(Color.WHITE);
        panel_button.add(bt_depositedetails);
        bt_depositedetails.addActionListener(this);
        
        
// calculate bill button 
        
        bt_calculatebill = new JButton("Calculate Bill");
        bt_calculatebill.setLayout(null);
        bt_calculatebill.setBounds(0, 150, 350, 60);
        bt_calculatebill.setBackground(new Color(23, 59, 108));
        bt_calculatebill.setBorder(null);
        bt_calculatebill.setFocusable(false);
        bt_calculatebill.setFont(new Font("Arial", Font.BOLD, 22));
        bt_calculatebill.setForeground(Color.WHITE);
        panel_button.add(bt_calculatebill);
        bt_calculatebill.addActionListener(this);
        
// Credit Button

        bt_credit = new JButton("Credit");
        bt_credit.setLayout(null);
        bt_credit.setBounds(0, 225, 350, 60);
        bt_credit.setBackground(new Color(23, 59, 108));
        bt_credit.setBorder(null);
        bt_credit.setFocusable(false);
        bt_credit.setFont(new Font("Arial", Font.BOLD, 22));
        bt_credit.setForeground(Color.WHITE);
        panel_button.add(bt_credit);
        bt_credit.addActionListener(this);
        
       
// icon logo left-top
        
        ImageIcon logo = new ImageIcon(ClassLoader.getSystemResource("icon/icon/logo2.png"));
        Image logo_1 = logo.getImage().getScaledInstance(90, 80, Image.SCALE_SMOOTH);
        ImageIcon logo_2 = new ImageIcon(logo_1);
        JLabel logo_3 = new JLabel(logo_2);
        logo_3.setBounds(30, 10, 90, 80);
        logo_3.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        logo_3.addMouseListener(new MouseAdapter() {
        
            @Override
        public void mouseClicked(MouseEvent e) {
        showDashboard();
        }
        });
        
        panel_top.add(logo_3);
        
// Project Title

        JLabel project_title = new JLabel("Electricity Billing System");
        project_title.setFont(new Font("Arial", Font.BOLD, 33));
        project_title.setForeground(new Color(20, 55, 100));
        project_title.setBounds(140, 25, 600, 50);
        
        panel_top.add(project_title);        
        
        
// add customer button top-left
        
        bt_addcustomer_1 = new JButton("Add Customer");
        bt_addcustomer_1.setLayout(null);
        bt_addcustomer_1.setBounds(1350, 30, 200, 40);
        bt_addcustomer_1.setBackground(new Color(23, 59, 108));
        bt_addcustomer_1.setBorder(null);
        bt_addcustomer_1.setFocusable(false);
        bt_addcustomer_1.setFont(new Font("Arial", Font.BOLD, 18));
        bt_addcustomer_1.setForeground(Color.WHITE);
        panel_top.add(bt_addcustomer_1);
        bt_addcustomer_1.addActionListener(this);
        
        
// account details buton and its icon image
        
        avatar = new JButton();
        avatar.setLayout(null);
        avatar.setBounds(1600, 20, 60, 60);
        avatar.setBackground(Color.WHITE);
        avatar.setBorder(null);
        avatar.setFocusable(false);
        avatar.setFont(new Font("Arial", Font.BOLD, 22));
        avatar.setForeground(Color.WHITE);
        avatar.addActionListener(this);
        panel_top.add(avatar);
        
        ImageIcon avatar_icon = new ImageIcon(ClassLoader.getSystemResource("icon/icon/avatar1.png"));
        Image avatar_icon_1 = avatar_icon.getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH);
        ImageIcon avatar_icon_2 = new ImageIcon(avatar_icon_1);
        JLabel avatar_icon_3 = new JLabel(avatar_icon_2);
        avatar_icon_3.setBounds(0, 0, 60, 60);
        avatar.add(avatar_icon_3);
        
        
      
        
//dashboard panel design        
   
        panel_dash = new JPanel();
        panel_dash.setLayout(null);
        panel_dash.setBounds(500, 200, 1300, 800);
        panel_dash.setBackground(Color.WHITE);
        panel_dash.setVisible(true);
        add(panel_dash);
        
                
        
// dashboard image 
        
        ImageIcon dashboard_image = new ImageIcon(ClassLoader.getSystemResource("icon/icon/admin.jfif"));
        Image dashboard_image_1 = dashboard_image.getImage().getScaledInstance(1300, 800, Image.SCALE_SMOOTH);
        ImageIcon dashboard_image_2 = new ImageIcon(dashboard_image_1);
        dashboard_image_3 = new JLabel(dashboard_image_2);
        dashboard_image_3.setBounds(0, 0, 1300, 800);
        panel_dash.add(dashboard_image_3);
        

        
        
        
//screen details
        
        setLayout(null);
        getContentPane().setBackground(new Color(238, 241, 255));
        setTitle("Admin Panel");
        setResizable(false);
        setSize(1400, 800);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setVisible(true);
    }
    
    

// button functions
    
    public void actionPerformed(ActionEvent ae){

        if (ae.getSource() == bt_customerdetails){
            panel_dash.removeAll();
            panel_dash.revalidate();
            panel_dash.repaint();
            
            customerdetails cd_panel = new customerdetails();
            cd_panel.setBounds(0,0, 1300, 800);
            panel_dash.add(cd_panel);
    }
        else if (ae.getSource() == bt_depositedetails){
            panel_dash.removeAll();
            panel_dash.revalidate();
            panel_dash.repaint();
            
            depositedetails dd_panel = new depositedetails();
            dd_panel.setBounds(0,0, 1300, 800);
            panel_dash.add(dd_panel);
    }
        else if (ae.getSource() == bt_calculatebill){System.out.println("Calculate Bill Clicked");

            panel_dash.removeAll();
            panel_dash.revalidate();
            panel_dash.repaint();
            
            calculatebill cb_panel = new calculatebill();
            cb_panel.setBounds(0,0, 1300, 800);
            panel_dash.add(cb_panel);
    }
        else if (ae.getSource() == bt_credit) {

            panel_dash.removeAll();
            panel_dash.revalidate();
            panel_dash.repaint();
            
            credit cr_panel = new credit();
            cr_panel.setBounds(0, 0, 1300, 800);
            panel_dash.add(cr_panel);
            panel_dash.revalidate();
            panel_dash.repaint();
}
        else if (ae.getSource() == bt_addcustomer_1){
            panel_dash.removeAll();
            panel_dash.revalidate();
            panel_dash.repaint();
            
            createnewcustomer cc_panel = new createnewcustomer();
            cc_panel.setBounds(0,0, 1300, 800);
            panel_dash.add(cc_panel);
    }
        else if (ae.getSource() == avatar){
            new logout();
    }
    }
    
// Return to Main Dashboard

private void showDashboard() {

    panel_dash.removeAll();

    
    panel_dash.add(dashboard_image_3);

    panel_dash.revalidate();
    panel_dash.repaint();
}
    
    public static void main(String[] args){
        new adminclass();
    }
}