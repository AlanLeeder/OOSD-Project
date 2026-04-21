import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;


public class CRUD {

    public void createUser(String name, String email, String password) {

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

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void createAppointment(int userID, int ServiceID, String date, String time){

        String sql = "INSERT INTO AppointmentTable " +
                "(UserID, ServiceID, AppointmentDate, AppointmentTime, Status) VALUES(?,?,?,?,?)";

        try(Connection conn = DriverManager.getConnection(
                "jdbc:mysql://127.0.0.1:3306/AppointmentBooking_schema",
                    "root",
                        "Brownted1");

            PreparedStatement stmt = conn.prepareStatement(sql))
        {
            stmt.setInt(1, userID);
            stmt.setInt(2,ServiceID);
            stmt.setString(3,date);
            stmt.setString(4, time);
            stmt.setString(5, "Booked");

            stmt.executeUpdate();
            System.out.println("Appointment Booked successfully");

        } catch (SQLException e){
            e.printStackTrace();
        }


    }

    public void retrieveBooking(int userId){

        String sql = """
                SELECT s.service_name,
                       a.appointment_date,
                       a.appointment_time,
                       a.status
                FROM AppointmentTable a
                JOIN ServiceTable s ON a.service_id = s.service_id
                WHERE a.user_id = ?
                """;

        try(Connection conn = DriverManager.getConnection(
                "jdbc:mysql://127.0.0.1:3306/AppointmentBooking_schema",
                "root",
                "Brownted1");

            PreparedStatement stmt = conn.prepareStatement(sql)){

            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();

            while(rs.next()){
                System.out.println(
                        rs.getString("Service_name") + " " +
                        rs.getDate("appointment_date") + " " +
                        rs.getTime("appointment_time") + " " +
                        rs.getString("status")
                );
            }

        }catch(SQLException e){
            e.printStackTrace();
        }

    }



    // MAIN METHOD
    public static void main(String[] args) {
        CRUD db = new CRUD();
        db.createUser("Alan Leeder", "Alanjosephleeder@email.com", "password123");
        db.createAppointment(1,1,"2026-01-26", "10:30:00");
        db.retrieveBooking(1);
    }
}

