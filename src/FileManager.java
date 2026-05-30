import java.io.*;
import java.util.*;

public class FileManager {
    private static final String FILE = "users.txt";

    public static void saveUser(User user) throws IOException {
        try (FileWriter fw = new FileWriter(FILE, true);
             BufferedWriter bw = new BufferedWriter(fw)) {
            bw.write(user.toFileString());
            bw.newLine();
        }
    }

    public static User authenticate(String username, String password) throws IOException {
        File f = new File(FILE);
        if (!f.exists()) return null;

        try (BufferedReader br = new BufferedReader(new FileReader(FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3 &&
                    parts[0].equals(username) &&
                    parts[1].equals(password)) {
                    String role = parts[2];
                    if (role.equals("Admin"))   return new Admin(username, password);
                    if (role.equals("Teacher")) return new Teacher(username, password);
                    return new User(username, password, role);
                }
            }
        }
        return null;
    }

    public static boolean userExists(String username) throws IOException {
        File f = new File(FILE);
        if (!f.exists()) return false;

        try (BufferedReader br = new BufferedReader(new FileReader(FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 1 && parts[0].equals(username)) return true;
            }
        }
        return false;
    }

    public static List<String[]> getAllUsers() throws IOException {
        List<String[]> users = new ArrayList<>();
        File f = new File(FILE);
        if (!f.exists()) return users;

        try (BufferedReader br = new BufferedReader(new FileReader(FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3) users.add(parts);
            }
        }
        return users;
    }
}
