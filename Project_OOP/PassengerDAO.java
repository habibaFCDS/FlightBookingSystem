import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PassengerDAO {

    public boolean addPassenger(Passenger passenger) {
        String sql = "INSERT INTO passengers (booking_id, name, passport_number, date_of_birth, special_requests) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, passenger.getBookingId());
            stmt.setString(2, passenger.getName());
            stmt.setString(3, passenger.getPassportNumber());
            stmt.setString(4, passenger.getDateOfBirth());
            stmt.setString(5, passenger.getSpecialRequests());

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public List<Passenger> getPassengersByBookingId(int bookingId) {
        List<Passenger> passengers = new ArrayList<>();
        String sql = "SELECT * FROM passengers WHERE booking_id = ?";

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, bookingId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Passenger p = new Passenger();
                // set data from rs
                passengers.add(p);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return passengers;
    }
}

