import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RetrieveBooking {

    public List<Booking> getBookings(int userId)throws SQLException {

        List<Booking> bookings = new ArrayList<>();

        String sql = """
                SELECT a.AppointmentID,
                       s.ServiceName,
                       a.AppointmentDate,
                       a.AppointmentTime,
                       a.Status
             
                FROM AppointmentTable a
                JOIN ServiceTable s ON a.ServiceID = s.ServiceID
                WHERE a.UserID = ?
                """;

        try (Connection conn = DriverManager.getConnection(
                "jdbc:mysql://127.0.0.1:3306/AppointmentBooking_schema",
                "root",
                "Brownted1");
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, userId);

            try (ResultSet rs = stmt.executeQuery()) {

                if (!rs.isBeforeFirst()) {
                    System.out.println("No appointments found.");
                }

                while (rs.next()) {
                    bookings.add(new Booking(
                            rs.getInt("AppointmentID"),
                            rs.getString("ServiceName"),
                            rs.getString("AppointmentDate"),
                            rs.getString("AppointmentTime"),
                            rs.getString("Status")
                    ));
                }
            }

        } catch (SQLSyntaxErrorException e) {
            System.out.println("System error while retrieving appointments");

        } catch (SQLTimeoutException e) {
            System.out.println("Temporary network failure");

        } catch (SQLException e) {
            e.printStackTrace();
            throw e;
        }

        finally {
            System.out.println(" ");
        }
        return bookings;
    }

}
