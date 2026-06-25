import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    private static final String URL = "jdbc:postgresql://localhost:5432/HealthNet";
    private static final String USER = "postgres";
    private static final String PASSWORD = "root";

    public static Connection getConnection() {
        try {
            Class.forName("org.postgresql.Driver");
            Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Connected to PostgreSQL database successfully!");
            return connection;
        } catch (ClassNotFoundException e) {
            System.err.println("PostgreSQL JDBC Driver not found. Falling back to local CSV data.");
        } catch (SQLException e) {
            System.err.println("PostgreSQL connection unavailable. Falling back to local CSV data.");
        }
        return null;
    }
}