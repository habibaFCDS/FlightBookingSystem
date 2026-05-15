public class Customer extends User {
    private String address;
    private String preferences;

    public Customer(int userId, String username, String password, String name, String email, String contactInfo, String address, String preferences) {
        super(userId, username, password, name, email, contactInfo, "customer");
        this.address = address;
        this.preferences = preferences;
    }

    @Override
    public void showDashboard() {
        System.out.println("Welcome to Customer Dashboard, " + name);
        // Show options...
    }

    // Getters & setters...
}
