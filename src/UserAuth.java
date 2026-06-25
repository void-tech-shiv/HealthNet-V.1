import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.HashMap;
import java.util.Map;

public class UserAuth {
    private static final Map<String, String> localUsers = new HashMap<>();

    public static void initializeDatabase() {
        Connection conn = DatabaseConnection.getConnection();
        if (conn == null) {
            return;
        }

        String createTableQuery = "CREATE TABLE IF NOT EXISTS Users (" +
                "username VARCHAR(50) PRIMARY KEY, " +
                "password VARCHAR(50) NOT NULL" +
                ");";

        try (Statement stmt = conn.createStatement()) {
            stmt.execute(createTableQuery);
        } catch (SQLException e) {
            System.err.println("Error initializing Users table: " + e.getMessage());
        }
    }

    public static boolean register(String username, String password) {
        Connection conn = DatabaseConnection.getConnection();
        if (conn != null) {
            String insertQuery = "INSERT INTO Users (username, password) VALUES (?, ?)";

            try (PreparedStatement pstmt = conn.prepareStatement(insertQuery)) {
                pstmt.setString(1, username);
                pstmt.setString(2, password);

                int rowsAffected = pstmt.executeUpdate();
                return rowsAffected > 0;
            } catch (SQLException e) {
                System.err.println("Registration failed (Username might already exist): " + e.getMessage());
            }
            return false;
        }

        if (localUsers.containsKey(username)) {
            return false;
        }

        localUsers.put(username, password);
        return true;
    }

    public static boolean login(String username, String password) {
        Connection conn = DatabaseConnection.getConnection();
        if (conn != null) {
            String selectQuery = "SELECT password FROM Users WHERE username = ?";

            try (PreparedStatement pstmt = conn.prepareStatement(selectQuery)) {
                pstmt.setString(1, username);
                try (ResultSet rs = pstmt.executeQuery()) {
                    if (rs.next()) {
                        String storedPassword = rs.getString("password");
                        return storedPassword.equals(password);
                    }
                }
            } catch (SQLException e) {
                System.err.println("Login failed: " + e.getMessage());
            }
            return false;
        }

        return localUsers.containsKey(username) && localUsers.get(username).equals(password);
    }
}
