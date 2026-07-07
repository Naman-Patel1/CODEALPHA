import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Market {
    private static List<Stock> stocks = new ArrayList<>();
    private static boolean simulating = false;

    public static List<Stock> getStocks() {
        return stocks;
    }

    public static void setStocks(List<Stock> loadedStocks) {
        stocks = loadedStocks;
    }

    public static Stock getStock(String symbol) {
        for (Stock stock : stocks) {
            if (stock.getSymbol().equalsIgnoreCase(symbol)) {
                return stock;
            }
        }
        return null;
    }

    public static void startSimulation() {
        if (simulating) return;
        simulating = true;
        Thread thread = new Thread(new Runnable() {
            @Override
            public void run() {
                Random rand = new Random();
                while (simulating) {
                    try {
                        Thread.sleep(3000);
                    } catch (InterruptedException e) {
                        break;
                    }
                    for (Stock stock : stocks) {
                        double price = stock.getPrice();
                        double changePct = (rand.nextDouble() * 3.0) - 1.5;
                        double newPrice = price * (1.0 + (changePct / 100.0));
                        if (newPrice < 1.0) newPrice = 1.0;
                        
                        stock.setPrice(Math.round(newPrice * 100.0) / 100.0);
                        stock.setChangePercent(Math.round(changePct * 100.0) / 100.0);
                    }
                    FileManager.saveStocks(stocks);
                }
            }
        });
        thread.setDaemon(true);
        thread.start();
    }

    public static void stopSimulation() {
        simulating = false;
    }
}
