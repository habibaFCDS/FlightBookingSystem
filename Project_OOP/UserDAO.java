import java.sql.*;

public class UserDAO {

    public User getUserByUsernameAndPassword(String username, String password) {
        String sql = "SELECT * FROM users WHERE username = ? AND password = ?";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, username);
            stmt.setString(2, password);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                int userId = rs.getInt("user_id");
                String role = rs.getString("role");
                String name = rs.getString("name");
                String email = rs.getString("email");
                String contactInfo = rs.getString("contact_info");

                switch (role.toLowerCase()) {
                    case "customer":
                        return CustomerDAO.getCustomerDetails(userId);
                    case "agent":
                        return AgentDAO.getAgentDetails(userId);
                    case "admin":
                        return AdminDAO.getAdminDetails(userId);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    public boolean createUser(String username, String password, String name, String email, String contactInfo, String role) {
        String sql = "INSERT INTO users (username, password, name, email, contact_info, role) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, username);
            stmt.setString(2, password);
            stmt.setString(3, name);
            stmt.setString(4, email);
            stmt.setString(5, contactInfo);
            stmt.setString(6, role.toLowerCase());

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}

