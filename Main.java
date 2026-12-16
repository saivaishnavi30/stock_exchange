
import java.util.List;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        OrderDAO orderDAO = new OrderDAO();
        TradeDAO tradeDAO = new TradeDAO();

        MatchingEngine matchingEngine =
                new MatchingEngine(orderDAO, tradeDAO);

        List<Order> pendingOrders = orderDAO.getPendingOrders();

        System.out.println("Loaded " + pendingOrders.size()
                + " pending orders from database.");

        int choice;

        do {

            System.out.println("\n===== STOCK EXCHANGE ORDER MATCHING ENGINE =====");
            System.out.println("1. Add Buy Order");
            System.out.println("2. Add Sell Order");
            System.out.println("3. Match Orders by Stock");
            System.out.println("4. View All Pending Orders");
            System.out.println("5. View All Completed Trades");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    addOrder(sc, orderDAO, "BUY");
                    break;

                case 2:
                    addOrder(sc, orderDAO, "SELL");
                    break;

                case 3:

                    System.out.print("Enter Stock Symbol to Match: ");
                    String matchSymbol = sc.nextLine().trim();

                    matchingEngine.matchOrdersByStock(matchSymbol);
                    break;

                case 4:

                    viewAllPendingOrders(orderDAO);
                    break;

                case 5:

                    tradeDAO.viewAllTrades();
                    break;

                case 6:

                    System.out.println("Exiting Stock Exchange Order Matching Engine.");
                    break;

                default:

                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 6);

        sc.close();
    }

    // Add Buy or Sell Order
    public static void addOrder(
            Scanner sc,
            OrderDAO orderDAO,
            String orderType) {

        System.out.print("Enter Stock Symbol: ");
        String stockSymbol = sc.nextLine().trim();

        System.out.print("Enter Trader ID: ");
        String traderId = sc.nextLine().trim();

        System.out.print("Enter Trader Name: ");
        String traderName = sc.nextLine().trim();

        System.out.print("Enter Price: ");
        double price = sc.nextDouble();

        System.out.print("Enter Quantity: ");
        int quantity = sc.nextInt();
        sc.nextLine();

        Order order = new Order(
                stockSymbol,
                orderType,
                traderId,
                traderName,
                price,
                quantity
        );

        orderDAO.addOrder(order);
    }

    // View all pending orders grouped by stock
    public static void viewAllPendingOrders(OrderDAO orderDAO) {

        List<Order> pendingOrders = orderDAO.getPendingOrders();

        Map<String, List<Order>> stockGroups = new LinkedHashMap<>();

        for (Order order : pendingOrders) {

            if (order.getStatus().equalsIgnoreCase("PENDING")) {

                String symbol = order.getStockSymbol().toUpperCase();

                stockGroups.computeIfAbsent(
                        symbol,
                        k -> new java.util.ArrayList<>()
                ).add(order);
            }
        }

        System.out.println("\n===== AVAILABLE STOCKS WITH PENDING ORDERS =====");

        if (stockGroups.isEmpty()) {
            System.out.println("No pending orders available.");
            return;
        }

        int stockCount = 1;

        for (String symbol : stockGroups.keySet()) {
            System.out.println(stockCount + ". " + symbol);
            stockCount++;
        }

        System.out.println("\n===== PENDING ORDERS BY STOCK =====");

        int totalOrders = 0;

        for (Map.Entry<String, List<Order>> entry : stockGroups.entrySet()) {

            String stockSymbol = entry.getKey();
            List<Order> orders = entry.getValue();

            System.out.println("\n========================================");
            System.out.println("STOCK SYMBOL: " + stockSymbol);
            System.out.println("========================================");

            for (Order order : orders) {

                totalOrders++;

                System.out.println("\nOrder ID: " + order.getOrderId());
                System.out.println("Trader: " + order.getTraderName());
                System.out.println("Trader ID: " + order.getTraderId());
                System.out.println("Order Type: " + order.getOrderType());
                System.out.println("Price: Rs. " + order.getPrice());
                System.out.println("Remaining Quantity: "
                        + order.getRemainingQuantity());
                System.out.println("Status: " + order.getStatus());
            }
        }

        System.out.println("\nTotal Pending Orders: " + totalOrders);
        System.out.println("========================================");
    }
}
