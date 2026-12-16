
import java.sql.Connection;
import java.sql.Statement;
import java.sql.SQLException;

public class SQL {

    public static void main(String[] args) {

        try {
            // Create Database
            Connection serverConnection = DBConnection.getServerConnection();
            Statement serverStatement = serverConnection.createStatement();

            serverStatement.executeUpdate(
                    "CREATE DATABASE IF NOT EXISTS stock_exchange"
            );

            serverStatement.close();
            serverConnection.close();

            // Create Tables
            Connection connection = DBConnection.getConnection();
            Statement statement = connection.createStatement();

            // Orders Table
            statement.executeUpdate(
                    "CREATE TABLE IF NOT EXISTS orders (" +
                    "order_id INT AUTO_INCREMENT PRIMARY KEY, " +
                    "stock_symbol VARCHAR(20), " +
                    "order_type VARCHAR(10), " +
                    "trader_id VARCHAR(20), " +
                    "trader_name VARCHAR(50), " +
                    "price DOUBLE, " +
                    "quantity INT, " +
                    "remaining_quantity INT, " +
                    "status VARCHAR(20), " +
                    "order_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP)"
            );

            // Add trader columns to existing orders table
            try {
                statement.executeUpdate(
                        "ALTER TABLE orders ADD COLUMN trader_id VARCHAR(20)"
                );
            } catch (SQLException e) {
                // Column already exists
            }

            try {
                statement.executeUpdate(
                        "ALTER TABLE orders ADD COLUMN trader_name VARCHAR(50)"
                );
            } catch (SQLException e) {
                // Column already exists
            }

            // Trades Table
            statement.executeUpdate(
                    "CREATE TABLE IF NOT EXISTS trades (" +
                    "trade_id INT AUTO_INCREMENT PRIMARY KEY, " +
                    "stock_symbol VARCHAR(20), " +
                    "buy_order_id INT, " +
                    "sell_order_id INT, " +
                    "price DOUBLE, " +
                    "quantity INT, " +
                    "trade_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP)"
            );

            statement.close();
            connection.close();

            System.out.println("Database and tables created successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
