import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FlightManager {
    private static final String DB_URL = "jdbc:sqlite3:db.db";

    public static List<Flight> searchFlights(String origin, String destination, String date) {
        List<Flight> flights = new ArrayList<>();

        try (Connection conn = DriverManager.getConnection(DB_URL)) {
            String query = "SELECT * FROM flights WHERE origin = ? AND destination = ? AND date = ?";
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setString(1, origin);
            pstmt.setString(2, destination);
            pstmt.setString(3, date);

            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                Flight flight = new Flight(
                        rs.getString("flightNumber"),
                        rs.getString("airline"),
                        rs.getString("origin"),
                        rs.getString("destination"),
                        rs.getString("departureTime"),
                        rs.getString("arrivalTime"),
                        rs.getInt("economySeats"),
                        rs.getInt("businessSeats"),
                        rs.getInt("firstClassSeats"),
                        rs.getDouble("economyPrice"),
                        rs.getDouble("businessPrice"),
                        rs.getDouble("firstClassPrice")
                );
                flights.add(flight);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return flights;
    }
}
