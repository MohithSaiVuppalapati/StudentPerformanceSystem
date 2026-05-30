import javax.swing.*;
import java.awt.*;

public class DashboardFrame extends JFrame {

    public DashboardFrame(User user) {
        setTitle("Dashboard - " + user.getRole());
        setSize(500, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel welcome = new JLabel("Logged in as: " + user.getUsername() + " [" + user.getRole() + "]");
        welcome.setFont(new Font("SansSerif", Font.BOLD, 14));
        panel.add(welcome, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new GridLayout(0, 1, 8, 8));

        if (user.getRole().equals("Admin")) {
            JButton manageBtn = new JButton("Manage Users");
            manageBtn.addActionListener(e -> new ManageUsersFrame());
            centerPanel.add(manageBtn);
        }

        if (user.getRole().equals("Teacher") || user.getRole().equals("Admin")) {
            JButton marksBtn = new JButton("Enter / View Marks");
            marksBtn.addActionListener(e -> new MarksFrame(user));
            centerPanel.add(marksBtn);
        }

        JButton reportBtn = new JButton("View Performance Report");
        reportBtn.addActionListener(e -> new ReportFrame());
        centerPanel.add(reportBtn);

        JButton logoutBtn = new JButton("Logout");
        logoutBtn.addActionListener(e -> { dispose(); new LoginFrame(); });
        centerPanel.add(logoutBtn);

        panel.add(centerPanel, BorderLayout.CENTER);
        add(panel);
        setVisible(true);
    }
}
