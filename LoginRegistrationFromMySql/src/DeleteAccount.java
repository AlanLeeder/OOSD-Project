import java.sql.*;

public class DeleteAccount {

    public void deleteAccount(int userId) throws SQLException {

        String sql = """
                DELETE FROM UsersTable
                WHERE UserID = ?
                """;

        try (Connection conn = DriverManager.getConnection(
                "jdbc:mysql://127.0.0.1:3306/AppointmentBooking_schema",
                "root",
                "Brownted1");
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, userId);

            int rowsDeleted = stmt.executeUpdate();

            if (rowsDeleted > 0) {
                System.out.println("Account was successfully deleted");
            } else {
                System.out.println("Account was not found");
            }

        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println(
                    "Account cannot be deleted because it has existing appointments"
            );

        } catch (SQLTimeoutException e) {
            System.out.println("Temporary network failure. Please try again.");

        } catch (SQLSyntaxErrorException e) {
            System.out.println("System error while deleting account.");

        } catch (SQLException e) {
            e.printStackTrace();
            throw e; // propagate unexpected DB errors

        } finally {
            System.out.println("Delete account attempt finished");
        }
    }

    public static void main(String[] args) {
        DeleteAccount delAcc = new DeleteAccount();
        try {
            delAcc.deleteAccount(6);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}