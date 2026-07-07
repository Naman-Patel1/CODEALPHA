import java.io.Serializable;

public class Transaction implements Serializable {
    private String type;
    private String symbol;
    private int quantity;
    private double price;
    private double total;
    private String timestamp;

    public Transaction(String type, String symbol, int quantity, double price, double total, String timestamp) {
        this.type = type;
        this.symbol = symbol;
        this.quantity = quantity;
        this.price = price;
        this.total = total;
        this.timestamp = timestamp;
    }

    public String getType() {
        return type;
    }

    public String getSymbol() {
        return symbol;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }

    public double getTotal() {
        return total;
    }

    public String getTimestamp() {
        return timestamp;
    }
}
