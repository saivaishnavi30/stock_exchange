
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class TradeDAO {

    // Save completed trade into database
    public void addTrade(
            String stockSymbol,
            int buyOrderId,
            int sellOrderId,
            double tradePrice,
            int tradeQuantity) {

        String query = "INSERT INTO trades "
                + "(stock_symbol, buy_order_id, sell_order_id, price, quantity) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, stockSymbol);
            ps.setInt(2, buyOrderId);
            ps.setInt(3, sellOrderId);
            ps.setDouble(4, tradePrice);
            ps.setInt(5, tradeQuantity);

            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Error saving trade: " + e.getMessage());
        }
    }

    // View completed trades for a particular stock
    public void viewTrades(String stockSymbol) {

        String query = "SELECT * FROM trades "
                + "WHERE stock_symbol = ? "
                + "ORDER BY trade_id DESC";

        boolean found = false;
        int count = 0;

        System.out.println("\n===== COMPLETED TRADES FOR STOCK "
                + stockSymbol + " =====");

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, stockSymbol);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    found = true;
                    count++;

                    System.out.println("\nTrade ID: "
                            + rs.getInt("trade_id"));

                    System.out.println("Stock Symbol: "
                            + rs.getString("stock_symbol"));

                    System.out.println("Buy Order ID: "
                            + rs.getInt("buy_order_id"));

                    System.out.println("Sell Order ID: "
                            + rs.getInt("sell_order_id"));

                    System.out.println("Trade Price: Rs. "
                            + rs.getDouble("price"));

                    System.out.println("Trade Quantity: "
                            + rs.getInt("quantity"));

                    System.out.println("--------------------------------");
                }
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving trades: "
                    + e.getMessage());
        }

        if (!found) {
            System.out.println("No completed trades found for stock "
                    + stockSymbol + ".");
        }

        System.out.println("\nTotal Completed Trades: " + count);
        System.out.println("======================================");
    }

    // View ALL completed trades grouped by stock symbol
    public void viewAllTrades() {

        String stockQuery =
                "SELECT DISTINCT stock_symbol FROM trades ORDER BY stock_symbol";

        String tradeQuery =
                "SELECT * FROM trades ORDER BY stock_symbol, trade_id";

        System.out.println("\n===== AVAILABLE STOCKS WITH COMPLETED TRADES =====");

        try (Connection con = DBConnection.getConnection();
             PreparedStatement stockPS = con.prepareStatement(stockQuery);
             ResultSet stockRS = stockPS.executeQuery()) {

            boolean stocksFound = false;
            int stockCount = 1;

            while (stockRS.next()) {

                stocksFound = true;

                System.out.println(stockCount + ". "
                        + stockRS.getString("stock_symbol"));

                stockCount++;
            }

            if (!stocksFound) {
                System.out.println("No completed trades available.");
                return;
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving stock symbols: "
                    + e.getMessage());
            return;
        }

        System.out.println("\n===== COMPLETED TRADES BY STOCK =====");

        String currentStock = "";
        int totalTrades = 0;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(tradeQuery);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                String stockSymbol = rs.getString("stock_symbol");

                if (!stockSymbol.equalsIgnoreCase(currentStock)) {

                    currentStock = stockSymbol;

                    System.out.println("\n========================================");
                    System.out.println("STOCK SYMBOL: " + currentStock);
                    System.out.println("========================================");
                }

                totalTrades++;

                System.out.println("\nTrade ID: "
                        + rs.getInt("trade_id"));

                System.out.println("Buy Order ID: "
                        + rs.getInt("buy_order_id"));

                System.out.println("Sell Order ID: "
                        + rs.getInt("sell_order_id"));

                System.out.println("Trade Price: Rs. "
                        + rs.getDouble("price"));

                System.out.println("Trade Quantity: "
                        + rs.getInt("quantity"));

                System.out.println("----------------------------------------");
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving completed trades: "
                    + e.getMessage());
        }

        System.out.println("\nTotal Completed Trades: " + totalTrades);
        System.out.println("========================================");
    }
}
