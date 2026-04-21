import java.sql.*;

public class DeleteAppointment {

    public void deleteAppointment(int appointmentId, int userId) throws SQLException{

        String sql = """
            DELETE FROM AppointmentTable
            WHERE AppointmentID = ? AND UserID = ?
            """;

        try (Connection conn = DriverManager.getConnection(
                "jdbc:mysql://127.0.0.1:3306/AppointmentBooking_schema",
                "root",
                "Brownted1");

             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, appointmentId);
            stmt.setInt(2, userId);

            int rowsDeleted = stmt.executeUpdate();

            if (rowsDeleted > 0) {
                System.out.println("Appointment cancelled successfully");
            } else {
                System.out.println("Appointment not found or not authorised");
            }

        }
        catch (SQLSyntaxErrorException e){
            System.out.println("System error while deleting account");
        }

        catch (SQLTimeoutException e){
            System.out.println("Temporary network failure. please try again");
        }

        catch (SQLException e) {
            e.printStackTrace();
            throw e;
        }

        finally {
            System.out.println("Delete appointment attempt finished");
        }
    }

    public static void main(String[] args) {
        DeleteAppointment delApp = new DeleteAppointment();
        try{
            delApp.deleteAppointment(2,1);
        }
        catch (SQLException e){
            e.printStackTrace();
        }

    }
}
