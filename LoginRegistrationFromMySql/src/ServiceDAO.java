import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ServiceDAO {

    public static List<Service> getServices() throws SQLException {

        List<Service> services = new ArrayList<>();

        Connection conn = DriverManager.getConnection(
                "jdbc:mysql://127.0.0.1:3306/AppointmentBooking_schema",
                "root",
                "Brownted1"
        );

        String sql = "SELECT ServiceID, ServiceName FROM ServiceTable";
        PreparedStatement stmt = conn.prepareStatement(sql);
        ResultSet rs = stmt.executeQuery();

        while (rs.next()) {
            services.add(new Service(
                    rs.getInt("ServiceID"),
                    rs.getString("ServiceName")
            ));
        }

        conn.close();
        return services;
    }
}
