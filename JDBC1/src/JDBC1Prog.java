import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class JDBC1Prog {
    public static void main(String[] args) {
        // Database credentials
        String url = "jdbc:mysql://127.0.0.1:3306/login_schema";
        String user = "root";
        String password = "Shk586724@";

        try {
            // Connect to database
            Connection connection = DriverManager.getConnection(url, user, password);
            System.out.println("Connected to database successfully!");

            // Create a statement
            Statement statement = connection.createStatement();

            // Execute query
            ResultSet resultSet = statement.executeQuery("SELECT * FROM users");

            // Print results
            System.out.println("\n--- User Table Data ---");
            while (resultSet.next()) {
                System.out.println("Username: " + resultSet.getString("username"));
                System.out.println("Password: " + resultSet.getString("password"));
                System.out.println("--------------------------");
            }

            // Close everything
            resultSet.close();
            statement.close();
            connection.close();
            System.out.println(" Connection closed successfully!");

        } catch (SQLException e) {
            System.out.println(" Error connecting to database:");
            e.printStackTrace();
        }
    }
}
//How It Works
//Connects to your MySQL login_schema database.
//Executes SELECT * FROM users.
//Iterates through all results using ResultSet.
//Prints each record’s username and password.