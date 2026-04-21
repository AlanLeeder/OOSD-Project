import java.sql.*;

public class UpdateBooking {

    public void updateBooking(int appointmentId, int userId, int serviceId, String date, String time) throws SQLException {

        String sql = """
            UPDATE AppointmentTable
            SET ServiceID = ?,
                AppointmentDate = ?,
                AppointmentTime = ?
            WHERE AppointmentID = ?
              AND UserID = ?
            """;

        try (Connection conn = DriverManager.getConnection(
                "jdbc:mysql://127.0.0.1:3306/AppointmentBooking_schema",
                "root",
                "Brownted1");
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, serviceId);
            stmt.setString(2, date);
            stmt.setString(3, time);
            stmt.setInt(4, appointmentId);
            stmt.setInt(5, userId);

            int rowsUpdated = stmt.executeUpdate();

            if (rowsUpdated > 0) {
                System.out.println("Appointment updated successfully");
            } else {
                System.out.println("No appointment found or you do not have permission to update it");
            }

        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println("That date and time are already booked. Please choose another slot.");

        } catch (SQLDataException e) {
            System.out.println("Invalid date or time format.");

        } catch (SQLTimeoutException e) {
            System.out.println("Temporary network failure. Please try again.");

        } catch (SQLSyntaxErrorException e) {
            System.out.println("System error while updating appointment.");

        } catch (SQLException e) {
            e.printStackTrace();
            throw e; // rethrow unexpected DB errors

        } finally {
            System.out.println("Update appointment attempt finished");
        }
    }

    public static void main(String[] args) {
        UpdateBooking upBook = new UpdateBooking();
        try {
            upBook.updateBooking(1, 1, 1, "2026-03-20", "14:30:00");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}