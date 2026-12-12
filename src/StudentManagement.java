import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

/** Console app that adds, lists, updates and deletes students in MySQL using JDBC. */
public class StudentManagement {

    private static final Scanner IN = new Scanner(System.in);

    public static void main(String[] args) {
        String url = env("DB_URL", "jdbc:mysql://localhost:3306/college");
        String user = env("DB_USER", "root");
        String password = env("DB_PASSWORD", "");

        try (Connection con = DriverManager.getConnection(url, user, password)) {
            System.out.println("Connected to the database.");
            while (true) {
                System.out.println("\n1. Add  2. List  3. Update CGPA  4. Delete  5. Exit");
                String choice = ask("Choice: ");
                try {
                    switch (choice) {
                        case "1": add(con); break;
                        case "2": list(con); break;
                        case "3": update(con); break;
                        case "4": delete(con); break;
                        case "5": return;
                        default: System.out.println("Enter a number from 1 to 5.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Please enter a valid number.");
                } catch (SQLException e) {
                    System.out.println("Database error: " + e.getMessage());
                }
            }
        } catch (SQLException e) {
            System.out.println("Could not connect: " + e.getMessage());
        }
    }

    private static void add(Connection con) throws SQLException {
        String sql = "INSERT INTO students (name, branch, cgpa) VALUES (?, ?, ?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, ask("Name: "));
            ps.setString(2, ask("Branch: "));
            ps.setDouble(3, Double.parseDouble(ask("CGPA: ")));
            ps.executeUpdate();
            System.out.println("Student added.");
        }
    }

    private static void list(Connection con) throws SQLException {
        String sql = "SELECT id, name, branch, cgpa FROM students ORDER BY id";
        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                System.out.printf("%d | %s | %s | %.2f%n", rs.getInt("id"),
                        rs.getString("name"), rs.getString("branch"), rs.getDouble("cgpa"));
            }
        }
    }

    private static void update(Connection con) throws SQLException {
        String sql = "UPDATE students SET cgpa = ? WHERE id = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(2, Integer.parseInt(ask("Student id: ")));
            ps.setDouble(1, Double.parseDouble(ask("New CGPA: ")));
            System.out.println(ps.executeUpdate() > 0 ? "Updated." : "No such student.");
        }
    }

    private static void delete(Connection con) throws SQLException {
        String sql = "DELETE FROM students WHERE id = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, Integer.parseInt(ask("Student id: ")));
            System.out.println(ps.executeUpdate() > 0 ? "Deleted." : "No such student.");
        }
    }

    private static String ask(String prompt) {
        System.out.print(prompt);
        return IN.hasNextLine() ? IN.nextLine().trim() : "5";
    }

    private static String env(String key, String fallback) {
        String value = System.getenv(key);
        return value == null ? fallback : value;
    }
}
