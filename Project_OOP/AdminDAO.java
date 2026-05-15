import java.sql.*;

public class AdminDAO {

    public static Administrator getAdminDetails(int userId) {
        String sql = "SELECT u.*, c.admin_id, c.security_level FROM users u JOIN administrators c ON u.user_id = c.admin_id WHERE u.user_id = ?";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return new Administrator(
                    userId,
                    rs.getString("username"),
                    rs.getString("password"),
                    rs.getString("name"),
                    rs.getString("email"),
                    rs.getString("contact_info"),
                    rs.getString("admin_id"),
                    rs.getString("security_level")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}

