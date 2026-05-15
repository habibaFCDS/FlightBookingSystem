import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FlightDAO {

    public List<Flight> searchFlights(String origin, String destination, String departureDate) {
        List<Flight> flights = new ArrayList<>();
        String sql = "SELECT * FROM flights WHERE origin = ? AND destination = ? AND DATE(departure_time) = ?";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setString(1, origin);
            stmt.setString(2, destination);
            stmt.setString(3, departureDate);

            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Flight f = new Flight();
                // set data using rs.getXXX()
                flights.add(f);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return flights;
    }

    // Method for addFlight() can also be added here
}
