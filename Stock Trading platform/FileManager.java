import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class FileManager {
    private static final String DATA_DIR = "Stock Trading platform/data/";
    private static final String STOCKS_FILE = DATA_DIR + "stocks.txt";
    private static final String PORTFOLIO_FILE = DATA_DIR + "portfolio.txt";
    private static final String TRANSACTIONS_FILE = DATA_DIR + "transactions.txt";

    public static void ensureDirectories() {
        File dir = new File(DATA_DIR);
        if (!dir.exists()) {
            dir.mkdirs();
        }
    }

    public static List<Stock> loadStocks() {
        ensureDirectories();
        List<Stock> stocks = new ArrayList<>();
        File file = new File(STOCKS_FILE);

        if (!file.exists()) {
            stocks.add(new Stock("AAPL", "Apple Inc.", 175.50));
            stocks.add(new Stock("MSFT", "Microsoft Corp.", 415.20));
            stocks.add(new Stock("GOOGL", "Alphabet Inc.", 152.80));
            stocks.add(new Stock("AMZN", "Amazon.com Inc.", 178.40));
            stocks.add(new Stock("TSLA", "Tesla Inc.", 171.20));
            stocks.add(new Stock("NVDA", "NVIDIA Corp.", 875.00));
            stocks.add(new Stock("NFLX", "Netflix Inc.", 610.30));
            stocks.add(new Stock("META", "Meta Platforms", 505.40));
            saveStocks(stocks);
            return stocks;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length == 4) {
                    stocks.add(new Stock(
                        data[0],
                        data[1],
                        Double.parseDouble(data[2]),
                        Double.parseDouble(data[3])
                    ));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return stocks;
    }

    public static void saveStocks(List<Stock> stocks) {
        ensureDirectories();
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(STOCKS_FILE))) {
            for (Stock s : stocks) {
                bw.write(s.getSymbol() + "," + s.getName() + "," + s.getPrice() + "," + s.getChangePercent());
                bw.newLine();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void loadPortfolio(User user) {
        ensureDirectories();
        File file = new File(PORTFOLIO_FILE);
        if (!file.exists()) {
            user.setBalance(10000.00);
            savePortfolio(user);
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length > 0) {
                    if (data[0].equals("BALANCE") && data.length == 2) {
                        user.setBalance(Double.parseDouble(data[1]));
                    } else if (data[0].equals("STOCK") && data.length == 4) {
                        String symbol = data[1];
                        int qty = Integer.parseInt(data[2]);
                        double avgPrice = Double.parseDouble(data[3]);
                        user.getPortfolio().getShares().put(symbol, qty);
                        user.getPortfolio().getAveragePrices().put(symbol, avgPrice);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void savePortfolio(User user) {
        ensureDirectories();
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(PORTFOLIO_FILE))) {
            bw.write("BALANCE," + user.getBalance());
            bw.newLine();
            
            Portfolio p = user.getPortfolio();
            for (Map.Entry<String, Integer> entry : p.getShares().entrySet()) {
                String symbol = entry.getKey();
                int qty = entry.getValue();
                double avgPrice = p.getAveragePrice(symbol);
                bw.write("STOCK," + symbol + "," + qty + "," + avgPrice);
                bw.newLine();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void logTransaction(Transaction t) {
        ensureDirectories();
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(TRANSACTIONS_FILE, true))) {
            bw.write(t.getType() + "," + t.getSymbol() + "," + t.getQuantity() + "," +
                     t.getPrice() + "," + t.getTotal() + "," + t.getTimestamp());
            bw.newLine();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static List<Transaction> loadTransactions() {
        ensureDirectories();
        List<Transaction> list = new ArrayList<>();
        File file = new File(TRANSACTIONS_FILE);
        if (!file.exists()) return list;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length == 6) {
                    list.add(new Transaction(
                        data[0],
                        data[1],
                        Integer.parseInt(data[2]),
                        Double.parseDouble(data[3]),
                        Double.parseDouble(data[4]),
                        data[5]
                    ));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
