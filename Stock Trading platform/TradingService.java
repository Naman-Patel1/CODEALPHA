import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class TradingService {
    
    public static boolean buyStock(User user, String symbol, int qty) {
        Stock stock = Market.getStock(symbol);
        if (stock == null || qty <= 0) return false;
        
        double cost = stock.getPrice() * qty;
        if (user.getBalance() < cost) return false;
        
        user.setBalance(user.getBalance() - cost);
        user.getPortfolio().addShares(symbol, qty, stock.getPrice());
        
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String timestamp = LocalDateTime.now().format(dtf);
        
        Transaction t = new Transaction("BUY", symbol, qty, stock.getPrice(), cost, timestamp);
        FileManager.logTransaction(t);
        FileManager.savePortfolio(user);
        return true;
    }

    public static boolean sellStock(User user, String symbol, int qty) {
        Stock stock = Market.getStock(symbol);
        if (stock == null || qty <= 0) return false;
        
        Portfolio portfolio = user.getPortfolio();
        if (portfolio.getQuantity(symbol) < qty) return false;
        
        double earnings = stock.getPrice() * qty;
        user.setBalance(user.getBalance() + earnings);
        portfolio.removeShares(symbol, qty);
        
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String timestamp = LocalDateTime.now().format(dtf);
        
        Transaction t = new Transaction("SELL", symbol, qty, stock.getPrice(), earnings, timestamp);
        FileManager.logTransaction(t);
        FileManager.savePortfolio(user);
        return true;
    }
}
