import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.util.ArrayList;

public class SearchFrame extends JFrame {

    public SearchFrame() {

        setTitle("Search Rooms");
        setSize(550, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        Theme.styleFrame(this);

        JPanel container = new JPanel(new BorderLayout(15, 15));
        container.setBorder(new EmptyBorder(20, 20, 20, 20));
        container.setBackground(Theme.BG_COLOR);

        JLabel titleLabel = new JLabel("Room Status & Catalog");
        Theme.styleTitleLabel(titleLabel);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        container.add(titleLabel, BorderLayout.NORTH);

        
        String[] columns = {"Room No", "Category", "Price", "Status"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        ArrayList<Room> rooms = Hotel.getRooms();
        for (Room room : rooms) {
            model.addRow(new Object[]{
                String.valueOf(room.getRoomNumber()),
                room.getCategory(),
                "₹ " + room.getPrice(),
                room.isAvailable() ? "🟢  Available" : "🔴  Booked"
            });
        }

        JTable table = new JTable(model);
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

        JScrollPane pane = new JScrollPane(table);
        pane.getViewport().setBackground(Color.WHITE);
        pane.setBorder(BorderFactory.createLineBorder(Theme.BORDER_COLOR));

        container.add(pane, BorderLayout.CENTER);
        add(container);

        setVisible(true);

    }

}