import java.sql.*;
public class App {
    public static void main(String[] args) throws Exception {
     Connection con = DriverManager.getConnection(
           url ="jdbc:mysql://localhost:3360/college",
           user ="root", 
           password = "ANMOL9571431186" );
           system.out.println(con);
           system.out.println(x : 'connection created');
           con.close();
        
    }
}
 