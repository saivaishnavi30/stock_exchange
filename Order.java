
public class Order {

    private int orderId;
    private String stockSymbol;
    private String orderType;
    private String traderId;
    private String traderName;
    private double price;
    private int quantity;
    private int remainingQuantity;
    private String status;

    public Order() {
    }

    public Order(String stockSymbol, String orderType,
                 String traderId, String traderName,
                 double price, int quantity) {

        this.stockSymbol = stockSymbol;
        this.orderType = orderType;
        this.traderId = traderId;
        this.traderName = traderName;
        this.price = price;
        this.quantity = quantity;
        this.remainingQuantity = quantity;
        this.status = "PENDING";
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public String getStockSymbol() {
        return stockSymbol;
    }

    public void setStockSymbol(String stockSymbol) {
        this.stockSymbol = stockSymbol;
    }

    public String getOrderType() {
        return orderType;
    }

    public void setOrderType(String orderType) {
        this.orderType = orderType;
    }

    public String getTraderId() {
        return traderId;
    }

    public void setTraderId(String traderId) {
        this.traderId = traderId;
    }

    public String getTraderName() {
        return traderName;
    }

    public void setTraderName(String traderName) {
        this.traderName = traderName;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public int getRemainingQuantity() {
        return remainingQuantity;
    }

    public void setRemainingQuantity(int remainingQuantity) {
        this.remainingQuantity = remainingQuantity;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
