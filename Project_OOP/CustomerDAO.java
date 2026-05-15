import java.sql.*;

public class CustomerDAO {

    public static Customer getCustomerDetails(int userId) {
        String sql = "SELECT u.*, c.address, c.preferences FROM users u JOIN customers c ON u.user_id = c.customer_id WHERE u.user_id = ?";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return new Customer(
                    userId,
                    rs.getString("username"),
                    rs.getString("password"),
                    rs.getString("name"),
                    rs.getString("email"),
                    rs.getString("contact_info"),
                    rs.getString("address"),
                    rs.getString("preferences")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}

