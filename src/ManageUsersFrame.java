import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;
import java.util.List;

public class ManageUsersFrame extends JFrame {

    public ManageUsersFrame() {
        setTitle("Manage Users");
        setSize(400, 350);
        setLocationRelativeTo(null);

        String[] cols = {"Username", "Role"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);

        try {
            List<String[]> users = FileManager.getAllUsers();
            for (String[] u : users) {
                model.addRow(new Object[]{u[0], u[2]});
            }
        } catch (IOException ignored) {}

        JTable table = new JTable(model);
        JScrollPane scroll = new JScrollPane(table);

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panel.add(new JLabel("All Registered Users", SwingConstants.CENTER), BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);

        add(panel);
        setVisible(true);
    }
}
