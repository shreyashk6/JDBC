import java.sql.*;
import java.util.Scanner;

public class MySQL {
    public static void main(String[] args) {
        String url = "jdbc:mysql://127.0.0.1:3306/login_schema";
        String username = "root";
        String password = "1234567890";

        // The SQL query from your image, using '?' as placeholders
        String sql = "INSERT INTO student (studentid, name, pass) VALUES (?, ?, ?)";

        try {
        // 1. Load and register the modern driver
            Class.forName("com.mysql.cj.jdbc.Driver");

        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC Driver not found.");
            e.printStackTrace();
            return; // Exit if the driver isn't found
        }

        // 2. Use try-with-resources to automatically close the connection
        try (Connection connection = DriverManager.getConnection(url, username, password);
        // 3. Create a PreparedStatement
             PreparedStatement ps = connection.prepareStatement(sql)) {
            System.out.println("Connected to database successfully!");
        //TRY TAKING USER INPUTS
            Scanner sc =  new Scanner(System.in);
            System.out.println("Enter StudentId");
            int id = sc.nextInt();
            System.out.println("Enter Student Name");
            String sname = sc.next();
            System.out.println("Enter Whether Student has Passed or Not(YES/NO)");
            String pass = sc.next();
        // 4. Set the values for the placeholders (?)  (I AM USING USER INPUT HERE)
            ps.setInt(1, id);
            ps.setString(2, sname);
            ps.setString(3, pass);

        // 5. Execute the INSERT statement
            int rowsAffected = ps.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("A new student was inserted successfully!");
            }

        } catch (SQLException e) {
            System.out.println("Error connecting to database or executing query:");
            e.printStackTrace();
        }
    }
}