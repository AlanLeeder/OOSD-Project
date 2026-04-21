import java.sql.*;
import java.sql.SQLSyntaxErrorException;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.sql.SQLTimeoutException;
import java.sql.SQLDataException;

public class CreateAccount
{
    public void createUser(String name, String email, String password)throws SQLException{

        String sql = "INSERT INTO UsersTable (name, email, password) VALUES (?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(
                "jdbc:mysql://127.0.0.1:3306/AppointmentBooking_schema",
                "root",
                "Brownted1");

             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, name);
            stmt.setString(2, email);
            stmt.setString(3, password);

            stmt.executeUpdate();
            System.out.println("User successfully added");

        }catch (SQLSyntaxErrorException e){
            System.out.println("There has been an error with creating your account");
        }

        catch (SQLIntegrityConstraintViolationException e){
            System.out.println("An account with the email already exists");
        }

        catch(SQLTimeoutException e){
            System.out.println("Temporary network failure");
        }

        catch(SQLDataException e){
            System.out.println("Invalid date type");
        }

        catch (SQLException e){
            e.printStackTrace();
            throw e;
        }

        finally {
            System.out.println("Create user attempt finished");
        }
    }

    public static void main(String[] args) {
        CreateAccount cre = new CreateAccount();
        try {
            cre.createUser("Alan", "Alanjosephleeder@gmail.com", "Brownted1");
        }catch (SQLException e){
            e.printStackTrace();
        }
    }
}


