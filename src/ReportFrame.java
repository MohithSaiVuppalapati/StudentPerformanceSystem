import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;
import java.util.*;

public class ReportFrame extends JFrame {

    public ReportFrame() {
        setTitle("Student Performance Report");
        setSize(600, 450);
        setLocationRelativeTo(null);

        String[] cols = {"Student ID", "Name", "Subject", "Marks", "Grade"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        loadReport(model);

        JTable table = new JTable(model);
        JScrollPane scroll = new JScrollPane(table);

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panel.add(new JLabel("Performance Report", SwingConstants.CENTER), BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);

        add(panel);
        setVisible(true);
    }

    private String getGrade(int marks) {
        if (marks >= 90) return "A+";
        if (marks >= 80) return "A";
        if (marks >= 70) return "B";
        if (marks >= 60) return "C";
        if (marks >= 50) return "D";
        return "F";
    }

    private void loadReport(DefaultTableModel model) {
        File f = new File("marks.txt");
        if (!f.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader("marks.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split(",");
                if (p.length == 4) {
                    int m = Integer.parseInt(p[3].trim());
                    model.addRow(new Object[]{p[0], p[1], p[2], p[3], getGrade(m)});
                }
            }
        } catch (IOException | NumberFormatException ignored) {}
    }
}
