import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class FlightBookingSystem {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginFrame());
    }
}

class LoginFrame extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JComboBox<String> roleBox;

    public LoginFrame() {
        setTitle("Login - Flight Booking System");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center the window

        initComponents();
        setVisible(true);
    }

    private void initComponents() {
        JPanel panel = new JPanel(new GridLayout(5, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        usernameField = new JTextField();
        passwordField = new JPasswordField();

        String[] roles = {"Customer", "Administrator", "Agent"};
        roleBox = new JComboBox<>(roles);

        JButton loginButton = new JButton("Login");

        panel.add(new JLabel("Username:"));
        panel.add(usernameField);
        panel.add(new JLabel("Password:"));
        panel.add(passwordField);
        panel.add(new JLabel("Select Role:"));
        panel.add(roleBox);
        panel.add(loginButton);

        add(panel);

        loginButton.addActionListener(new LoginListener());
    }

    private class LoginListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String user = usernameField.getText();
            String pass = new String(passwordField.getPassword());
            String role = (String) roleBox.getSelectedItem();

            // التحقق البسيط هنا، ممكن تربطه بقاعدة بيانات بعدين
            if (user.equals("admin") && pass.equals("1234") && role.equals("Administrator")) {
                JOptionPane.showMessageDialog(LoginFrame.this, "Admin Logged In!");
                // افتح لوحة المسؤول
            } else if (role.equals("Customer")) {
                JOptionPane.showMessageDialog(LoginFrame.this, "Customer Logged In!");
                // افتح لوحة العميل
            } else if (role.equals("Agent")) {
                JOptionPane.showMessageDialog(LoginFrame.this, "Agent Logged In!");
                // افتح لوحة الوكيل
            } else {
                JOptionPane.showMessageDialog(LoginFrame.this, "Invalid credentials");
            }
        }
    }
}
