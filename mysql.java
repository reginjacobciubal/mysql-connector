import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class mysql {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/shop_db";
        String user = "root";
        String password = "1234";
    

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(url, user, password);

            // Display all users
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM users");

            String output = "";
            while (rs.next()) {
                String name = rs.getString("name");
                String email = rs.getString("email");
                output += "Name: " + name + "\n";
                output += "Email: " + email + "\n\n";
            }
            System.out.println(output);

            rs.close();
            stmt.close();
            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

