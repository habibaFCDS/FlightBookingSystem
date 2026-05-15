import java.util.List;

public class BookingSystem {

    private UserDAO userDAO = new UserDAO();
    private FlightDAO flightDAO = new FlightDAO();
    private BookingDAO bookingDAO = new BookingDAO();
    private PassengerDAO passengerDAO = new PassengerDAO();
    private PaymentDAO paymentDAO = new PaymentDAO();

    private User currentUser;

    // تسجيل الدخول
    public boolean login(String username, String password) {
        User user = userDAO.getUserByUsernameAndPassword(username, password);
        if (user != null) {
            currentUser = user;
            return true;
        }
        return false;
    }

    public void logout() {
        currentUser = null;
    }

    public User getCurrentUser() {
        return currentUser;
    }

    // البحث عن رحلات
    public List<Flight> searchFlights(String origin, String destination, String date) {
        return flightDAO.searchFlights(origin, destination, date);
    }

    // إنشاء حجز جديد
    public boolean createBooking(Booking booking, List<Passenger> passengers) {
        boolean success = bookingDAO.createBooking(booking);
        if (!success) return false;

        for (Passenger p : passengers) {
            p.setBookingId(booking.getBookingId()); // لازم نعرف ID الحجز الجديد
            passengerDAO.addPassenger(p);
        }

        return true;
    }

    // تنفيذ الدفع
    public boolean processPayment(Payment payment) {
        return paymentDAO.processPayment(payment);
    }

    // استرجاع حجز العميل
    public List<Booking> getCustomerBookings(int customerId) {
        return bookingDAO.getBookingsByCustomerId(customerId);
    }

    // إضافة مستخدم جديد
    public boolean registerUser(String username, String password, String name, String email, String contact, String role) {
        return userDAO.createUser(username, password, name, email, contact, role);
    }

}

