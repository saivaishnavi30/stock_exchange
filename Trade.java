
public class Trade {

    private String stockSymbol;
    private int buyOrderId;
    private int sellOrderId;
    private double price;
    private int quantity;

    public Trade(String stockSymbol, int buyOrderId,
                 int sellOrderId, double price, int quantity) {

        this.stockSymbol = stockSymbol;
        this.buyOrderId = buyOrderId;
        this.sellOrderId = sellOrderId;
        this.price = price;
        this.quantity = quantity;
    }

    public String getStockSymbol() {
        return stockSymbol;
    }

    public int getBuyOrderId() {
        return buyOrderId;
    }

    public int getSellOrderId() {
        return sellOrderId;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }
}

