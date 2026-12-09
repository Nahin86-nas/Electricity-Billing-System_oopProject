
package javaant;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;



public class customerclass extends JFrame implements ActionListener{
    JButton bt_paybill, bt_billdetails, bt_generatebill, bt_accountdetails, avatar;
    JButton bt_credit;
    JPanel panel_dash_bg, panel_dash;
    JLabel text, dashboard_image_3;
    String meter;
    
    customerclass(String meter){
        
        this.meter = meter;
        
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
        

// pay bill button        

        bt_paybill = new JButton("Pay Bill");
        bt_paybill.setLayout(null);
        bt_paybill.setBounds(0, 0, 350, 60);
        bt_paybill.setBackground(new Color(23, 59, 108));
        bt_paybill.setBorder(null);
        bt_paybill.setFocusable(false);
        bt_paybill.setFont(new Font("Arial", Font.BOLD, 22));
        bt_paybill.setForeground(Color.WHITE);
        panel_button.add(bt_paybill);
        bt_paybill.addActionListener(this);
        
        
// bill details button 
        
        bt_billdetails = new JButton("Bill Details");
        bt_billdetails.setLayout(null);
        bt_billdetails.setBounds(0, 75, 350, 60);
        bt_billdetails.setBackground(new Color(23, 59, 108));
        bt_billdetails.setBorder(null);
        bt_billdetails.setFocusable(false);
        bt_billdetails.setFont(new Font("Arial", Font.BOLD, 22));
        bt_billdetails.setForeground(Color.WHITE);
        panel_button.add(bt_billdetails);
        bt_billdetails.addActionListener(this);
        
        
// generate bill button 
        
        bt_generatebill = new JButton("Generate Bill");
        bt_generatebill.setLayout(null);
        bt_generatebill.setBounds(0, 150, 350, 60);
        bt_generatebill.setBackground(new Color(23, 59, 108));
        bt_generatebill.setBorder(null);
        bt_generatebill.setFocusable(false);
        bt_generatebill.setFont(new Font("Arial", Font.BOLD, 22));
        bt_generatebill.setForeground(Color.WHITE);
        panel_button.add(bt_generatebill);
        bt_generatebill.addActionListener(this);
        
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
        
// account details button top-left
        
        bt_accountdetails = new JButton("Account Details");
        bt_accountdetails.setLayout(null);
        bt_accountdetails.setBounds(1350, 30, 200, 40);
        bt_accountdetails.setBackground(new Color(23, 59, 108));
        bt_accountdetails.setBorder(null);
        bt_accountdetails.setFocusable(false);
        bt_accountdetails.setFont(new Font("Arial", Font.BOLD, 18));
        bt_accountdetails.setForeground(Color.WHITE);
        panel_top.add(bt_accountdetails);
        bt_accountdetails.addActionListener(this);
        
        
// account details button and its icon image
        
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
        
        ImageIcon dashboard_image = new ImageIcon(ClassLoader.getSystemResource("icon/icon/Electricity Customer Panel Welcome Banner.png"));
        Image dashboard_image_1 = dashboard_image.getImage().getScaledInstance(1300, 800, Image.SCALE_SMOOTH);
        ImageIcon dashboard_image_2 = new ImageIcon(dashboard_image_1);
        dashboard_image_3 = new JLabel(dashboard_image_2);
        dashboard_image_3.setBounds(0, 0, 1300, 800);
        panel_dash.add(dashboard_image_3);
        

        
        
        
//screen details
        
        setLayout(null);
        getContentPane().setBackground(new Color(238, 241, 255));
        setTitle("Customer Panel");
        setResizable(false);
        setSize(1400, 800);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setVisible(true);
    }
    
    

// button functions
    
    public void actionPerformed(ActionEvent ae){
        if (ae.getSource() == bt_paybill){
            panel_dash.removeAll();
            panel_dash.revalidate();
            panel_dash.repaint();
            
            paybill cc_panel = new paybill(meter);
            cc_panel.setBounds(0,0, 1300, 800);
            panel_dash.add(cc_panel);
            
    }
        else if (ae.getSource() == bt_billdetails){
            panel_dash.removeAll();
            panel_dash.revalidate();
            panel_dash.repaint();
            
            billdetails cd_panel = new billdetails(meter);
            cd_panel.setBounds(0,0, 1300, 800);
            panel_dash.add(cd_panel);
    }
        else if (ae.getSource() == bt_generatebill){
            panel_dash.removeAll();
            panel_dash.revalidate();
            panel_dash.repaint();
            
            generatebill dd_panel = new generatebill(meter);
            dd_panel.setBounds(0,0, 1300, 800);
            panel_dash.add(dd_panel);
    }
        else if (ae.getSource() == bt_accountdetails){;

            panel_dash.removeAll();
            panel_dash.revalidate();
            panel_dash.repaint();
            
            viewinformation cb_panel = new viewinformation(meter);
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
        new customerclass("");
    }
}