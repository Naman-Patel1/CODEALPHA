import java.util.Map;

public class PortfolioManager {

    public static double getPortfolioValue(User user) {
        double value = 0.0;
        Portfolio portfolio = user.getPortfolio();
        for (Map.Entry<String, Integer> entry : portfolio.getShares().entrySet()) {
            String symbol = entry.getKey();
            int qty = entry.getValue();
            Stock stock = Market.getStock(symbol);
            if (stock != null) {
                value += stock.getPrice() * qty;
            }
        }
        return Math.round(value * 100.0) / 100.0;
    }

    public static double getPortfolioCost(User user) {
        double cost = 0.0;
        Portfolio portfolio = user.getPortfolio();
        for (Map.Entry<String, Integer> entry : portfolio.getShares().entrySet()) {
            String symbol = entry.getKey();
            int qty = entry.getValue();
            double avgPrice = portfolio.getAveragePrice(symbol);
            cost += avgPrice * qty;
        }
        return Math.round(cost * 100.0) / 100.0;
    }

    public static double getNetWorth(User user) {
        return Math.round((user.getBalance() + getPortfolioValue(user)) * 100.0) / 100.0;
    }

    public static double getUnrealizedPnL(User user) {
        return Math.round((getPortfolioValue(user) - getPortfolioCost(user)) * 100.0) / 100.0;
    }
}
