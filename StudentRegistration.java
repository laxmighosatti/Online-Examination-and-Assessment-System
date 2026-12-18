
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class StudentRegistration {

    public static String registerStudent(
            String name,
            String username,
            String email,
            String phone,
            String password) {

        String sql = "INSERT INTO students "
                + "(name, username, email, phone, password) "
                + "VALUES (?, ?, ?, ?, ?)";

        if (name == null || name.isBlank()
                || username == null || username.isBlank()
                || email == null || email.isBlank()
                || phone == null || phone.isBlank()
                || password == null || password.isBlank()) {
            return "All fields are required.";
        }

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, username);
            ps.setString(3, email);
            ps.setString(4, phone);
            ps.setString(5, password);

            ps.executeUpdate();

            return "Student registration successful!";

        } catch (SQLException e) {
            e.printStackTrace();

            if (e.getErrorCode() == 1062) {
                return "Username already exists.";
            }

            return "Database error: " + e.getMessage();
        }
    }
}
