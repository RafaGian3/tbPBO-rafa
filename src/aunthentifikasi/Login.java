package aunthentifikasi;
import database.DBConnection;
import java.sql.*;
import java.util.Scanner;

//Poin a: implementasi class
public class Login {
    
    public static boolean login(Scanner sc) {
        
        System.out.print("Username: ");
        String u = sc.nextLine();
        System.out.print("Password: ");
        String p = sc.nextLine();
        
        //Poin f: penerapan exception handling
        try {
            Connection c = DBConnection.getConnection();
            PreparedStatement ps = c.prepareStatement(
                "SELECT * FROM admin WHERE username=? AND password=?"
            );
            ps.setString(1, u);
            ps.setString(2, p);

            ResultSet rs = ps.executeQuery();
            return rs.next();
           

        } catch (Exception e) {
            return false;
        }
    }
}