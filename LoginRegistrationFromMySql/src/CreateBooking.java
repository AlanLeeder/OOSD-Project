import java.sql.*;

public class CreateBooking {

    public void createAppointment(int userID, int serviceID, String date, String time) throws SQLException {

        String sql = "INSERT INTO AppointmentTable " +
                "(UserID, ServiceID, AppointmentDate, AppointmentTime, Status) " +
                "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(
                "jdbc:mysql://127.0.0.1:3306/AppointmentBooking_schema",
                "root",
                "Brownted1");
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, userID);
            stmt.setInt(2, serviceID);
            stmt.setString(3, date);
            stmt.setString(4, time);
            stmt.setString(5, "Booked");

            stmt.executeUpdate();
            System.out.println("Appointment booked successfully");

        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println(
                    "An appointment for this date and time has already been booked"
            );

        } catch (SQLDataException e) {
            System.out.println("Invalid date or time format");

        } catch (SQLTimeoutException e) {
            System.out.println("Temporary network failure");

        } catch (SQLSyntaxErrorException e) {
            System.out.println("System error while booking appointment");

        } catch (SQLException e) {
            e.printStackTrace();
            throw e; // propagate unexpected DB errors

        } finally {
            System.out.println("Create appointment attempt finished");
        }
    }

    public static void main(String[] args) {
        CreateBooking creB = new CreateBooking();
        try {
            creB.createAppointment(1, 1, "2026-02-26", "10:00");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
