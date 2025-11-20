import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class MyApp {

    // Database credentials
    static final String URL = "jdbc:mysql://localhost:3310/shop_db";
    static final String USER = "root";
    static final String PASSWORD = "admin";

    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);

            // CREATE
            // createUser(conn, "Regin Ciubal", "regin.ciubal@example.com");
            // createUser(conn, "Maria Santos", "mariasantos@example.com");

            // READ
            displayUsers(conn);

            // // UPDATE
            // updateUser(conn, "regin.ciubal@example.com", "regin Updated", "helloworld@example.com");

            // // DELETE
            deleteUser(conn, "mariasantos@example.com");

            // // Display again to see changes
             displayUsers(conn);

            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // CREATE function
    public static void createUser(Connection conn, String name, String email) {
        try {
            PreparedStatement stmt = conn.prepareStatement("INSERT INTO users (name, email) VALUES (?, ?)");
            stmt.setString(1, name);
            stmt.setString(2, email);
            int rows = stmt.executeUpdate();
            if (rows > 0) System.out.println("User created: " + name);
            stmt.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // READ function
    public static void displayUsers(Connection conn) {
        try {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM users");

            System.out.println("=== Users List ===");
            while (rs.next()) {
                String name = rs.getString("name");
                String email = rs.getString("email");
                System.out.println("Name: " + name);
                System.out.println("Email: " + email);
                System.out.println();
            }
            rs.close();
            stmt.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // UPDATE function
    public static void updateUser(Connection conn, String oldEmail, String newName, String newEmail) {
        try {
            PreparedStatement stmt = conn.prepareStatement(
                "UPDATE users SET name = ?, email = ? WHERE email = ?"
            );
            stmt.setString(1, newName);
            stmt.setString(2, newEmail);
            stmt.setString(3, oldEmail);

            int rowsUpdated = stmt.executeUpdate();
            if (rowsUpdated > 0) System.out.println("User updated successfully.");
            else System.out.println("No user found with email: " + oldEmail);

            stmt.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // DELETE function
    public static void deleteUser(Connection conn, String email) {
        try {
            PreparedStatement stmt = conn.prepareStatement("DELETE FROM users WHERE email = ?");
            stmt.setString(1, email);

            int rowsDeleted = stmt.executeUpdate();
            if (rowsDeleted > 0) System.out.println("User deleted successfully.");
            else System.out.println("No user found with email: " + email);

            stmt.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}



//To compile and run
//javac -cp ".;mysql-connector-j-9.5.0.jar" MyApp.java
//java -cp ".;mysql-connector-j-9.5.0.jar" MyApp