import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

public class Portfolio implements Serializable {
    private Map<String, Integer> shares = new HashMap<>();
    private Map<String, Double> averagePrices = new HashMap<>();

    public Map<String, Integer> getShares() {
        return shares;
    }

    public Map<String, Double> getAveragePrices() {
        return averagePrices;
    }

    public int getQuantity(String symbol) {
        return shares.getOrDefault(symbol, 0);
    }

    public double getAveragePrice(String symbol) {
        return averagePrices.getOrDefault(symbol, 0.0);
    }

    public void addShares(String symbol, int qty, double buyPrice) {
        int currentQty = getQuantity(symbol);
        double currentAvg = getAveragePrice(symbol);
        
        int newQty = currentQty + qty;
        double newAvg = ((currentAvg * currentQty) + (buyPrice * qty)) / newQty;
        
        shares.put(symbol, newQty);
        averagePrices.put(symbol, newAvg);
    }

    public void removeShares(String symbol, int qty) {
        int currentQty = getQuantity(symbol);
        if (qty >= currentQty) {
            shares.remove(symbol);
            averagePrices.remove(symbol);
        } else {
            shares.put(symbol, currentQty - qty);
        }
    }
}
