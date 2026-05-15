public class Administrator extends User {
    private int admin_id;
    private String security_level ;

    public Administrator(int userId, String username, String password, String name, String email, String contactInfo, int admin_id, String security_level) {
        super(userId, username, password, name, email, contactInfo, "customer");
        this.admin_id = admin_id;
        this.security_level = security_level;
    }

    @Override
    public void showDashboard() {
        System.out.println("Welcome to Customer Dashboard, " + name);
        // Show options...
    }

    // Getters & setters...
}
