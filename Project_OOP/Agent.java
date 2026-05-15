public class Agent extends User {
    private String department;
    private String commission;

    public Agent(int userId, String username, String password, String name, String email, String contactInfo, String department , String commission ) {
        super(userId, username, password, name, email, contactInfo, "customer");
        this.department = department;
        this.commission = commission;
    }

    @Override
    public void showDashboard() {
        System.out.println("Welcome to Customer Dashboard, " + name);
        // Show options...
    }

    // Getters & setters...
}

