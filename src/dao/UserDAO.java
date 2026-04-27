package dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserDAO {

    // REGISTER
    public void register(String username, String password) {

        try {
            Connection conn = DBConnection.getConnection();

            String query = "INSERT INTO users (username, password) VALUES (?, ?)";

            PreparedStatement ps = conn.prepareStatement(query);

            ps.setString(1, username);
            ps.setString(2, password);

            ps.executeUpdate();

            System.out.println("User registered successfully!");

        } catch (Exception e) {
            System.out.println("Error in registration");
            e.printStackTrace();
        }
    }

    // LOGIN
     public int login(String username, String password) {

    try {
        Connection conn = DBConnection.getConnection();

        String query = "SELECT id FROM users WHERE username=? AND password=?";

        PreparedStatement ps = conn.prepareStatement(query);

        ps.setString(1, username.trim());
        ps.setString(2, password.trim());

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            System.out.println("Login successful!");
            return rs.getInt("id");
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return -1;
}
}
    

