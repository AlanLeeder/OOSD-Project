import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnector {
    public static void main(String[] args) {
        String url = "jdbc:mysql://127.0.0.1:3306/AppointmentBooking_schema"; // renamed without space
        String user = "root";
        String password = "Brownted1"; // your MySQL password

        try {
            Connection con = DriverManager.getConnection(url, user, password);
            if (con != null) {
                System.out.println("Connection Successful!");
                con.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}


