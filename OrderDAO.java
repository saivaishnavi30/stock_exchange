
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class OrderDAO {

    public void addOrder(Order order) {

        String query = "INSERT INTO orders " +
                "(stock_symbol, order_type, trader_id, trader_name, " +
                "price, quantity, remaining_quantity, status) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(
                     query, PreparedStatement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, order.getStockSymbol());
            ps.setString(2, order.getOrderType());
            ps.setString(3, order.getTraderId());
            ps.setString(4, order.getTraderName());
            ps.setDouble(5, order.getPrice());
            ps.setInt(6, order.getQuantity());
            ps.setInt(7, order.getRemainingQuantity());
            ps.setString(8, order.getStatus());

            ps.executeUpdate();

            ResultSet keys = ps.getGeneratedKeys();

            if (keys.next()) {
                order.setOrderId(keys.getInt(1));
            }

            System.out.println("Order added successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateOrder(Order order) {

        String query = "UPDATE orders SET remaining_quantity = ?, status = ? " +
                "WHERE order_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(query)) {

            ps.setInt(1, order.getRemainingQuantity());
            ps.setString(2, order.getStatus());
            ps.setInt(3, order.getOrderId());

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public ArrayList<Order> getPendingOrders() {

        ArrayList<Order> orders = new ArrayList<>();

        String query = "SELECT * FROM orders WHERE remaining_quantity > 0";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Order order = new Order();

                order.setOrderId(rs.getInt("order_id"));
                order.setStockSymbol(rs.getString("stock_symbol"));
                order.setOrderType(rs.getString("order_type"));
                order.setTraderId(rs.getString("trader_id"));
                order.setTraderName(rs.getString("trader_name"));
                order.setPrice(rs.getDouble("price"));
                order.setQuantity(rs.getInt("quantity"));
                order.setRemainingQuantity(rs.getInt("remaining_quantity"));
                order.setStatus(rs.getString("status"));

                orders.add(order);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return orders;
    }
}
