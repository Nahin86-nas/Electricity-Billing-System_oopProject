
package javaant;
import java.sql.*;

public class server {
    Connection c;
    Statement s;
    server(){
        try{
            c = DriverManager.getConnection("jdbc:mysql://localhost:3306/ebs", "root", "123456");
            s = c.createStatement();
        }
        catch (Exception e){
            e.printStackTrace();
        }
    }
    

}