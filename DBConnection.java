
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String SERVER_URL =
            "jdbc:mysql://127.0.0.1:3306/?useSSL=false&allowPublicKeyRetrieval=true";

    private static final String DATABASE_URL =
            "jdbc:mysql://127.0.0.1:3306/stock_exchange?useSSL=false&allowPublicKeyRetrieval=true";

    private static final String USER = "stockuser";
    private static final String PASSWORD = "Stock1234";

    public static Connection getServerConnection() throws SQLException {
        return DriverManager.getConnection(SERVER_URL, USER, PASSWORD);
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DATABASE_URL, USER, PASSWORD);
    }
}
