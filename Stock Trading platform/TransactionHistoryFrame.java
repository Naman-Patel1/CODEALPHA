import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
public class TransactionHistoryFrame extends JFrame {
    private JTable table;
    private DefaultTableModel tableModel;

    public TransactionHistoryFrame() {
        setTitle("Transaction Ledger");
        setSize(700, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        Theme.styleFrame(this);

        JPanel container = new JPanel(new BorderLayout(15, 15));
        container.setBorder(new EmptyBorder(20, 20, 20, 20));
        container.setBackground(Theme.BG_COLOR);

        JLabel titleLabel = new JLabel("Completed Trades Ledger", SwingConstants.CENTER);
        Theme.styleTitleLabel(titleLabel);
        container.add(titleLabel, BorderLayout.NORTH);

        String[] columns = {"Type", "Symbol", "Quantity", "Execution Price", "Total Cost", "Execution Time"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(tableModel);
        table.setFont(Theme.FONT_BODY);
        table.setRowHeight(30);
        table.setGridColor(Theme.BORDER_COLOR);
        table.setSelectionBackground(new Color(219, 234, 254));
        table.setSelectionForeground(Theme.TEXT_DARK);

        table.getTableHeader().setDefaultRenderer(new javax.swing.table.DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                JLabel label = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                label.setBackground(Theme.PRIMARY);
                label.setForeground(Color.WHITE);
                label.setFont(Theme.FONT_BUTTON);
                label.setHorizontalAlignment(SwingConstants.CENTER);
                label.setBorder(BorderFactory.createEmptyBorder(8, 5, 8, 5));
                return label;
            }
        });
        table.getTableHeader().setReorderingAllowed(false);

        table.getColumnModel().getColumn(0).setCellRenderer(new javax.swing.table.DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int col) {
                JLabel l = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, col);
                l.setHorizontalAlignment(SwingConstants.CENTER);
                String valStr = (value != null) ? value.toString() : "";
                if (valStr.equalsIgnoreCase("BUY")) {
                    l.setForeground(new Color(16, 185, 129));
                    l.setText("🟢 BUY");
                } else if (valStr.equalsIgnoreCase("SELL")) {
                    l.setForeground(Theme.DANGER);
                    l.setText("🔴 SELL");
                }
                return l;
            }
        });

        loadTransactionData();

        JScrollPane pane = new JScrollPane(table);
        pane.getViewport().setBackground(Color.WHITE);
        pane.setBorder(BorderFactory.createLineBorder(Theme.BORDER_COLOR));
        container.add(pane, BorderLayout.CENTER);

        add(container);
        setVisible(true);
    }

    private void loadTransactionData() {
        tableModel.setRowCount(0);
        List<Transaction> transactions = FileManager.loadTransactions();
        for (int i = transactions.size() - 1; i >= 0; i--) {
            Transaction t = transactions.get(i);
            tableModel.addRow(new Object[]{
                t.getType(),
                t.getSymbol(),
                t.getQuantity(),
                "$" + String.format("%.2f", t.getPrice()),
                "$" + String.format("%.2f", t.getTotal()),
                t.getTimestamp()
            });
        }
    }
}
