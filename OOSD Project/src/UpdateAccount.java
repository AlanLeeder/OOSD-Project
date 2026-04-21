import java.sql.*;
import java.sql.SQLSyntaxErrorException;

public class UpdateAccount {

    public void updateAccount(int userId, String name, String email, String password) throws SQLException{

        String sql;
        boolean updatePassword = password != null  && !password.isEmpty();

        if (updatePassword){
            sql = "UPDATE UsersTable SET Name= ?, Email=?, Password=? WHERE UserID=?";
        }
        else{
            sql = "UPDATE UsersTable SET Name=?, Email=? WHERE UserID=?";
        }

        try (Connection conn = DriverManager.getConnection(
                "jdbc:mysql://127.0.0.1:3306/AppointmentBooking_schema",
                "root",
                "Brownted1");

             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, name);
            stmt.setString(2, email);

            if(updatePassword){
                stmt.setString(3,password);
                stmt.setInt(4,userId);
            }else{
                stmt.setInt(3,userId);
            }

            int rowsUpdated = stmt.executeUpdate();
            System.out.println("Rows updated" + rowsUpdated);

            if (rowsUpdated > 0) {
                System.out.println("Account updated successfully");
            } else {
                System.out.println("No user found with that ID");
            }

        }catch(SQLSyntaxErrorException e){
            System.out.println("An error has occurred while trying to update your account");
        }

        catch(SQLIntegrityConstraintViolationException e){
            System.out.println("This email address is already in use. please enter another one");
        }

        catch(SQLDataException e){
            System.out.println("Invalid data type");
        }

        catch (SQLTimeoutException e){
            System.out.println("Temporary network issue");
        }
        catch (SQLException e) {
            e.printStackTrace();
            throw e;
        }

        finally {
            System.out.println("An attempt has been made to update your account");
        }
    }
}
