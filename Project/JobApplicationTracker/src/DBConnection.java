
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    // MySQL database details
    private static final String URL =
            "jdbc:mysql://localhost:3306/JobTracker";

    private static final String USERNAME = "root";

    private static final String PASSWORD = "Mysql@123";

    public static Connection getConnection() throws SQLException {

    return DriverManager.getConnection(
        URL, USERNAME, PASSWORD
    );

}

    public static void main(String[] args) {

        try {
            // Establish connection
            Connection con = DriverManager.getConnection(
                    URL, USERNAME, PASSWORD
            );

            System.out.println("Database connected successfully!");

            System.out.println("Connection Status: " + !con.isClosed());

            // Close connection
            con.close();

        } catch (SQLException e) {

            System.out.println("Database connection failed!");

            e.printStackTrace();
        }
    }
}

