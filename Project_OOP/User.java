public abstract class User {
    protected int userId;
    protected String username;
    protected String password;
    protected String name;
    protected String email;
    protected String contactInfo;
    protected String role;

    public User(int userId, String username, String password, String name, String email, String contactInfo, String role) {
        this.userId = userId;
        this.username = username;
        this.password = password;
        this.name = name;
        this.email = email;
        this.contactInfo = contactInfo;
        this.role = role;
    }

    public abstract void showDashboard();

    // Getters & setters...
}