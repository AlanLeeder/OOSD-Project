import java.sql.*;

public class Login {

    public User loginUser(String email, String password) throws SQLException {

        String sql = """
                SELECT * FROM UsersTable
                WHERE email = ? AND password = ?
                """;

        try (Connection conn = DriverManager.getConnection(
                "jdbc:mysql://127.0.0.1:3306/AppointmentBooking_schema",
                "root",
                "Brownted1");

             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, email);
            stmt.setString(2, password);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                System.out.println("User successfully logged in");
                return new User(
                        rs.getInt("UserID")
                );
            } else {
                System.out.println("Invalid email or password");
                return null;
            }

        } catch (SQLSyntaxErrorException e) {
            System.out.println("SQL syntax error in login query.");
            return null;

        } catch (SQLTimeoutException e) {
            System.out.println("Database connection timed out.");
            return null;

        } catch (SQLException e) {
            System.out.println("General database error occurred.");
            e.printStackTrace();
            throw e;

        } finally {
            System.out.println("Login attempt finished.");
        }
    }
}
