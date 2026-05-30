import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class LoginFrame extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;
    private JComboBox<String> roleBox;
    private JLabel statusLabel;
    private JTabbedPane tabs;

    public LoginFrame() {
        setTitle("Student Performance Report System");
        setSize(420, 320);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        tabs = new JTabbedPane();
        tabs.addTab("Login",        buildLoginPanel());
        tabs.addTab("Register",     buildRegisterPanel());

        add(tabs);
        setVisible(true);
    }

    private JPanel buildLoginPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(8, 10, 8, 10);
        c.fill = GridBagConstraints.HORIZONTAL;

        JTextField loginUser = new JTextField(18);
        JPasswordField loginPass = new JPasswordField(18);
        JLabel loginStatus = new JLabel(" ");
        loginStatus.setForeground(Color.RED);

        c.gridx = 0; c.gridy = 0; panel.add(new JLabel("Username:"), c);
        c.gridx = 1;              panel.add(loginUser, c);
        c.gridx = 0; c.gridy = 1; panel.add(new JLabel("Password:"), c);
        c.gridx = 1;              panel.add(loginPass, c);

        JButton loginBtn = new JButton("Login");
        c.gridx = 0; c.gridy = 2; c.gridwidth = 2;
        panel.add(loginBtn, c);

        c.gridy = 3;
        panel.add(loginStatus, c);

        loginBtn.addActionListener(e -> {
            String u = loginUser.getText().trim();
            String p = new String(loginPass.getPassword()).trim();
            if (u.isEmpty() || p.isEmpty()) {
                loginStatus.setText("Please fill in all fields.");
                return;
            }
            try {
                User user = FileManager.authenticate(u, p);
                if (user != null) {
                    loginStatus.setForeground(new Color(0, 128, 0));
                    loginStatus.setText("Welcome, " + user.getRole() + " " + u + "!");
                    openDashboard(user);
                } else {
                    loginStatus.setForeground(Color.RED);
                    loginStatus.setText("Invalid credentials.");
                }
            } catch (IOException ex) {
                loginStatus.setText("Error: " + ex.getMessage());
            }
        });

        return panel;
    }

    private JPanel buildRegisterPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(8, 10, 8, 10);
        c.fill = GridBagConstraints.HORIZONTAL;

        JTextField regUser = new JTextField(18);
        JPasswordField regPass = new JPasswordField(18);
        JComboBox<String> regRole = new JComboBox<>(new String[]{"User", "Teacher", "Admin"});
        JLabel regStatus = new JLabel(" ");
        regStatus.setForeground(Color.RED);

        c.gridx = 0; c.gridy = 0; panel.add(new JLabel("Username:"), c);
        c.gridx = 1;              panel.add(regUser, c);
        c.gridx = 0; c.gridy = 1; panel.add(new JLabel("Password:"), c);
        c.gridx = 1;              panel.add(regPass, c);
        c.gridx = 0; c.gridy = 2; panel.add(new JLabel("Role:"), c);
        c.gridx = 1;              panel.add(regRole, c);

        JButton regBtn = new JButton("Register");
        c.gridx = 0; c.gridy = 3; c.gridwidth = 2;
        panel.add(regBtn, c);

        c.gridy = 4;
        panel.add(regStatus, c);

        regBtn.addActionListener(e -> {
            String u = regUser.getText().trim();
            String p = new String(regPass.getPassword()).trim();
            String r = (String) regRole.getSelectedItem();
            if (u.isEmpty() || p.isEmpty()) {
                regStatus.setText("Please fill in all fields.");
                return;
            }
            try {
                if (FileManager.userExists(u)) {
                    regStatus.setForeground(Color.RED);
                    regStatus.setText("Username already exists.");
                    return;
                }
                User newUser;
                if (r.equals("Admin"))        newUser = new Admin(u, p);
                else if (r.equals("Teacher")) newUser = new Teacher(u, p);
                else                          newUser = new User(u, p, "User");

                FileManager.saveUser(newUser);
                regStatus.setForeground(new Color(0, 128, 0));
                regStatus.setText("Registered successfully!");
            } catch (IOException ex) {
                regStatus.setText("Error: " + ex.getMessage());
            }
        });

        return panel;
    }

    private void openDashboard(User user) {
        dispose();
        new DashboardFrame(user);
    }
}
