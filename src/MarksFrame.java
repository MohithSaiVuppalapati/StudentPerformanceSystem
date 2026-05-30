import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;
import java.util.*;

public class MarksFrame extends JFrame {
    private static final String MARKS_FILE = "marks.txt";

    public MarksFrame(User teacher) {
        setTitle("Marks Entry");
        setSize(550, 420);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        String[] cols = {"Student ID", "Name", "Subject", "Marks"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        JTable table = new JTable(model);
        loadMarks(model);

        JPanel form = new JPanel(new GridLayout(2, 4, 8, 8));
        JTextField idField   = new JTextField();
        JTextField nameField = new JTextField();
        JTextField subField  = new JTextField();
        JTextField markField = new JTextField();

        form.add(new JLabel("Student ID"));
        form.add(new JLabel("Name"));
        form.add(new JLabel("Subject"));
        form.add(new JLabel("Marks"));
        form.add(idField); form.add(nameField); form.add(subField); form.add(markField);

        JButton addBtn = new JButton("Add Entry");
        JLabel status = new JLabel(" ");

        addBtn.addActionListener(e -> {
            String id   = idField.getText().trim();
            String name = nameField.getText().trim();
            String sub  = subField.getText().trim();
            String mark = markField.getText().trim();

            if (id.isEmpty() || name.isEmpty() || sub.isEmpty() || mark.isEmpty()) {
                status.setText("Fill all fields.");
                return;
            }
            try {
                int m = Integer.parseInt(mark);
                if (m < 0 || m > 100) { status.setText("Marks must be 0-100."); return; }

                try (FileWriter fw = new FileWriter(MARKS_FILE, true);
                     BufferedWriter bw = new BufferedWriter(fw)) {
                    bw.write(id + "," + name + "," + sub + "," + mark);
                    bw.newLine();
                }
                model.addRow(new Object[]{id, name, sub, mark});
                idField.setText(""); nameField.setText(""); subField.setText(""); markField.setText("");
                status.setText("Entry saved.");
            } catch (NumberFormatException ex) {
                status.setText("Marks must be a number.");
            } catch (IOException ex) {
                status.setText("Error saving: " + ex.getMessage());
            }
        });

        panel.add(form, BorderLayout.NORTH);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        JPanel south = new JPanel(new BorderLayout());
        south.add(addBtn, BorderLayout.WEST);
        south.add(status, BorderLayout.CENTER);
        panel.add(south, BorderLayout.SOUTH);

        add(panel);
        setVisible(true);
    }

    private void loadMarks(DefaultTableModel model) {
        File f = new File(MARKS_FILE);
        if (!f.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(MARKS_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split(",");
                if (p.length == 4) model.addRow(p);
            }
        } catch (IOException ignored) {}
    }
}
