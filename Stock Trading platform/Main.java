import javax.swing.SwingUtilities;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        FileManager.ensureDirectories();
        List<Stock> stocks = FileManager.loadStocks();
        Market.setStocks(stocks);
        Market.startSimulation();

        Theme.applyTheme();

        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new LoginFrame();
            }
        });
    }
}
