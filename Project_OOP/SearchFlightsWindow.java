import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class SearchFlightsWindow extends JFrame {
    private JTextField originField, destinationField, dateField;
    private JTextArea resultArea;

    public SearchFlightsWindow(String username) {
        setTitle("بحث عن رحلات");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JLabel originLabel = new JLabel("من:");
        JLabel destinationLabel = new JLabel("إلى:");
        JLabel dateLabel = new JLabel("تاريخ الرحلة (YYYY-MM-DD):");

        originField = new JTextField(10);
        destinationField = new JTextField(10);
        dateField = new JTextField(10);

        JButton searchButton = new JButton("بحث");
        resultArea = new JTextArea();
        resultArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(resultArea);

        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new GridLayout(4, 2));
        inputPanel.add(originLabel);
        inputPanel.add(originField);
        inputPanel.add(destinationLabel);
        inputPanel.add(destinationField);
        inputPanel.add(dateLabel);
        inputPanel.add(dateField);
        inputPanel.add(new JLabel());
        inputPanel.add(searchButton);

        add(inputPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        searchButton.addActionListener(e -> searchFlights());

        setVisible(true);
    }

    private void searchFlights() {
        String origin = originField.getText().trim();
        String destination = destinationField.getText().trim();
        String date = dateField.getText().trim();

        if ( origin.isEmpty() || destination.isEmpty()||  Date.isEmpty()) {
            JOptionPane.showMessageDialog(this, "يرجى ملء جميع الحقول", "خطأ", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String url = "jdbc:sqlite3:db"; // تأكد من أن اسم قاعدة البيانات صحيح

        String query = "SELECT flightNumber, airline, origin, destination, departureTime, arrivalTime, availableSeats FROM flights WHERE origin = ? AND destination = ? AND DATE(departureTime) = ?";

        try (Connection conn = DriverManager.getConnection(url);
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, origin);
            pstmt.setString(2, destination);
            pstmt.setString(3, date);

            ResultSet rs = pstmt.executeQuery();

            resultArea.setText("");
            boolean hasResults = false;
            while (rs.next()) {
                hasResults = true;
                String flightInfo = String.format("رقم الرحلة: %s | شركة الطيران: %s | من: %s | إلى: %s | وقت المغادرة: %s | وقت الوصول: %s | المقاعد المتاحة: %d\n",
                        rs.getString("flightNumber"),
                        rs.getString("airline"),
                        rs.getString("origin"),
                        rs.getString("destination"),
                        rs.getString("departureTime"),
                        rs.getString("arrivalTime"),
                        rs.getInt("availableSeats"));
                resultArea.append(flightInfo);
            }

            if (!hasResults) {
                resultArea.setText("لا توجد رحلات متاحة للبيانات المدخلة.");
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "حدث خطأ أثناء البحث عن الرحلات:\n" + e.getMessage(), "خطأ", JOptionPane.ERROR_MESSAGE);
        }
    }
}
