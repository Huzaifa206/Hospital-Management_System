
package hospital.management.system;
import java.sql.*;
import javax.swing.JOptionPane;
public class ConnectionToDB {
    
    Connection conn = null;
    PreparedStatement pst = null;
    ResultSet re = null;

    public Connection establishConnection(){
        try {
            Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
            conn = DriverManager.getConnection("jdbc:ucanaccess://D:\\Hospital.accdb");
//            JOptionPane.showMessageDialog(null, "Connected");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
        return conn;
    }
}
