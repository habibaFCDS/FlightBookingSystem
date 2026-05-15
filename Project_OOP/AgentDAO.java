import java.sql.*;

public class AgentDAO {

    public static Agent getAgentDetails(int userId) {
        String sql = "SELECT u.*, c.department, c.commission FROM users u JOIN agents c ON u.user_id = c.agent_id WHERE u.user_id = ?";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return new Agent(
                    userId,
                    rs.getString("username"),
                    rs.getString("password"),
                    rs.getString("name"),
                    rs.getString("email"),
                    rs.getString("contact_info"),
                    rs.getString("department"),
                    rs.getString("commission")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}

