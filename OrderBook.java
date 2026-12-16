
import java.util.PriorityQueue;
import java.util.Comparator;

public class OrderBook {

    private PriorityQueue<Order> buyOrders;
    private PriorityQueue<Order> sellOrders;

    public OrderBook() {

        buyOrders = new PriorityQueue<>(
                Comparator.comparingDouble(Order::getPrice)
                        .reversed()
                        .thenComparingInt(Order::getOrderId));

        sellOrders = new PriorityQueue<>(
                Comparator.comparingDouble(Order::getPrice)
                        .thenComparingInt(Order::getOrderId));
    }

    public PriorityQueue<Order> getBuyOrders() {
        return buyOrders;
    }

    public PriorityQueue<Order> getSellOrders() {
        return sellOrders;
    }

    public void addBuyOrder(Order order) {
        buyOrders.add(order);
    }

    public void addSellOrder(Order order) {
        sellOrders.add(order);
    }
}
