public class Teacher extends User {
    public Teacher(String username, String password) {
        super(username, password, "Teacher");
    }

    public void enterMarks() {
        System.out.println("[Teacher] Entering marks...");
    }
}
