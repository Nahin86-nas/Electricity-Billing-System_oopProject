
package javaant;
import javax.swing.*;
import java.awt.*;

public class loading extends JFrame implements Runnable{
    Thread t;
    loading(){
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/icon/Electricity Billing System.png"));
        Image i2 = i1.getImage().getScaledInstance(700,400, Image.SCALE_SMOOTH);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        add(image);
        setSize(600,400);
        setUndecorated(true);
        
        t = new Thread(this);
        t.start();
        
        setLocationRelativeTo(null);
        setVisible(true);
    }
        public void run(){
            try{
                Thread.sleep(2000);
                setVisible(false);
                new logIn();
            }
        catch(Exception e){
                e.printStackTrace();
            }
    }
    
    public static void main(String[] args){
        new loading();
    }
}