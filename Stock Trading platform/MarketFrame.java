import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
public class MarketFrame extends JFrame {
    private JTable table;
    private DefaultTableModel tableModel;
    private Timer refreshTimer;

    public MarketFrame() {
        setTitle("Real-Time Market Watch");
        setSize(600, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        Theme.styleFrame(this);

        JPanel container = new JPanel(new BorderLayout(15, 15));
        container.setBorder(new EmptyBorder(20, 20, 20, 20));
        container.setBackground(Theme.BG_COLOR);

        JLabel titleLabel = new JLabel("Live Market Prices", SwingConstants.CENTER);
        Theme.styleTitleLabel(titleLabel);
        container.add(titleLabel, BorderLayout.NORTH);

        String[] columns = {"Symbol", "Company Name", "Current Price", "Daily Change"};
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

        table.getColumnModel().getColumn(3).setCellRenderer(new javax.swing.table.DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int col) {
                JLabel l = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, col);
                l.setHorizontalAlignment(SwingConstants.CENTER);
                String valStr = (value != null) ? value.toString() : "";
                if (valStr.startsWith("+")) {
                    l.setForeground(new Color(16, 185, 129));
                } else if (valStr.startsWith("-")) {
                    l.setForeground(Theme.DANGER);
                } else {
                    l.setForeground(Theme.TEXT_MUTED);
                }
                return l;
            }
        });

        updateTableData();

        JScrollPane pane = new JScrollPane(table);
        pane.getViewport().setBackground(Color.WHITE);
        pane.setBorder(BorderFactory.createLineBorder(Theme.BORDER_COLOR));
        container.add(pane, BorderLayout.CENTER);

        add(container);

        refreshTimer = new Timer(3000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateTableData();
            }
        });
        refreshTimer.start();

        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosed(java.awt.event.WindowEvent e) {
                refreshTimer.stop();
            }
        });

        setVisible(true);
    }

    private void updateTableData() {
        int selectedRow = table.getSelectedRow();
        tableModel.setRowCount(0);
        List<Stock> stocks = Market.getStocks();
        for (Stock s : stocks) {
            String changeStr = (s.getChangePercent() >= 0 ? "+" : "") + s.getChangePercent() + "%";
            tableModel.addRow(new Object[]{
                s.getSymbol(),
                s.getName(),
                "$" + String.format("%.2f", s.getPrice()),
                changeStr
            });
        }
        if (selectedRow != -1 && selectedRow < table.getRowCount()) {
            table.setRowSelectionInterval(selectedRow, selectedRow);
        }
    }
}
