
import java.util.*;

public class MatchingEngine {

    private OrderDAO orderDAO;
    private TradeDAO tradeDAO;

    public MatchingEngine(OrderDAO orderDAO, TradeDAO tradeDAO) {
        this.orderDAO = orderDAO;
        this.tradeDAO = tradeDAO;
    }

    public void matchOrdersByStock(String stockSymbol) {

        List<Order> allOrders = orderDAO.getPendingOrders();

        List<Order> buyOrders = new ArrayList<>();
        List<Order> sellOrders = new ArrayList<>();

        for (Order order : allOrders) {

            if (order.getStockSymbol().equalsIgnoreCase(stockSymbol)
                    && order.getStatus().equalsIgnoreCase("PENDING")) {

                if (order.getOrderType().equalsIgnoreCase("BUY")) {
                    buyOrders.add(order);
                } else if (order.getOrderType().equalsIgnoreCase("SELL")) {
                    sellOrders.add(order);
                }
            }
        }

        System.out.println("\n========================================");
        System.out.println("STOCK SYMBOL: " + stockSymbol);
        System.out.println("========================================");

        if (buyOrders.isEmpty()) {
            System.out.println("\nNO TRADE OCCURRED.");
            System.out.println("Reason: No BUY orders are available for " + stockSymbol + ".");
            System.out.println("The SELL orders cannot be executed without a buyer.");
            return;
        }

        if (sellOrders.isEmpty()) {
            System.out.println("\nNO TRADE OCCURRED.");
            System.out.println("Reason: No SELL orders are available for " + stockSymbol + ".");
            System.out.println("The BUY orders cannot be executed without a seller.");
            return;
        }

        // Price-time priority
        buyOrders.sort((a, b) -> {
            int priceComparison = Double.compare(b.getPrice(), a.getPrice());

            if (priceComparison == 0) {
                return Integer.compare(a.getOrderId(), b.getOrderId());
            }

            return priceComparison;
        });

        sellOrders.sort((a, b) -> {
            int priceComparison = Double.compare(a.getPrice(), b.getPrice());

            if (priceComparison == 0) {
                return Integer.compare(a.getOrderId(), b.getOrderId());
            }

            return priceComparison;
        });

        boolean tradeOccurred = false;

        int buyIndex = 0;
        int sellIndex = 0;

        while (buyIndex < buyOrders.size() && sellIndex < sellOrders.size()) {

            Order buyer = buyOrders.get(buyIndex);
            Order seller = sellOrders.get(sellIndex);

            System.out.println("\n--- BUYER AND SELLER EVALUATION ---");

            System.out.println("Potential Buyer: " + buyer.getTraderName()
                    + " (Trader ID: " + buyer.getTraderId() + ")");

            System.out.println("Potential Seller: " + seller.getTraderName()
                    + " (Trader ID: " + seller.getTraderId() + ")");

            System.out.println("Stock Symbol: " + stockSymbol);
            System.out.println("Buyer Offered Price: Rs. " + buyer.getPrice());
            System.out.println("Seller Asking Price: Rs. " + seller.getPrice());

            // Check price compatibility
            if (buyer.getPrice() < seller.getPrice()) {

                double difference = seller.getPrice() - buyer.getPrice();

                System.out.println("\n========== NO TRADE OCCURRED ==========");

                System.out.println("Reason 1: Buyer offers less than seller's asking price.");
                System.out.println("Reason 2: The orders are not price-compatible.");
                System.out.println("Reason 3: Price difference is Rs. " + difference);

                System.out.println("Conclusion: Both orders remain pending.");

                break;
            }

            // Calculate trade quantity
            int tradeQuantity = Math.min(
                    buyer.getRemainingQuantity(),
                    seller.getRemainingQuantity()
            );

            // Trade price is seller's asking price
            double tradePrice = seller.getPrice();

            System.out.println("\n========== TRADE EXECUTED ==========");

            System.out.println("Buyer: " + buyer.getTraderName());
            System.out.println("Seller: " + seller.getTraderName());
            System.out.println("Stock Symbol: " + stockSymbol);
            System.out.println("Trade Price: Rs. " + tradePrice);
            System.out.println("Trade Quantity: " + tradeQuantity);

            System.out.println("Reason: Buyer's offered price is greater than or equal to seller's asking price.");

            // Update remaining quantities
            buyer.setRemainingQuantity(
                    buyer.getRemainingQuantity() - tradeQuantity
            );

            seller.setRemainingQuantity(
                    seller.getRemainingQuantity() - tradeQuantity
            );

            // Update order statuses
            if (buyer.getRemainingQuantity() == 0) {
                buyer.setStatus("COMPLETED");
            } else {
                buyer.setStatus("PENDING");
            }

            if (seller.getRemainingQuantity() == 0) {
                seller.setStatus("COMPLETED");
            } else {
                seller.setStatus("PENDING");
            }

            // Update database
            orderDAO.updateOrder(buyer);
            orderDAO.updateOrder(seller);

            tradeDAO.addTrade(
                    stockSymbol,
                    buyer.getOrderId(),
                    seller.getOrderId(),
                    tradePrice,
                    tradeQuantity
            );

            tradeOccurred = true;

            System.out.println("Buyer Remaining Quantity: "
                    + buyer.getRemainingQuantity());

            System.out.println("Seller Remaining Quantity: "
                    + seller.getRemainingQuantity());

            System.out.println("====================================");

            // Move to next order if completely executed
            if (buyer.getRemainingQuantity() == 0) {
                buyIndex++;
            }

            if (seller.getRemainingQuantity() == 0) {
                sellIndex++;
            }
        }

        System.out.println("\n========== MATCHING SUMMARY ==========");

        if (tradeOccurred) {
            System.out.println("Trade matching completed for stock " + stockSymbol + ".");
        } else {
            System.out.println("NO TRADE OCCURRED.");
            System.out.println("Reason: No price-compatible BUY and SELL orders were found.");
        }

        System.out.println("Unmatched orders remain pending.");
    }
}
