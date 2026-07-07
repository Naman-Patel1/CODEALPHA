import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.util.ArrayList;

public class ViewBookingFrame extends JFrame {

    public ViewBookingFrame() {

        setTitle("View Bookings");
        setSize(750, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        Theme.styleFrame(this);

        JPanel container = new JPanel(new BorderLayout(15, 15));
        container.setBorder(new EmptyBorder(20, 20, 20, 20));
        container.setBackground(Theme.BG_COLOR);

        JLabel titleLabel = new JLabel("Current Reservations & Bookings");
        Theme.styleTitleLabel(titleLabel);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        container.add(titleLabel, BorderLayout.NORTH);

        
        String[] columns = {"Customer", "Room No", "Category", "Amount", "Check-In", "Check-Out", "Payment"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        ArrayList<String> bookings = FileManager.getBookings();
        for (String booking : bookings) {
            String[] data = booking.split(",");
            if (data.length >= 4) {
                String customer = data[0];
                String room = data[1];
                String category = data[2];
                String amount = "₹" + data[3];
                String checkIn = data.length > 4 ? data[4] : "N/A";
                String checkOut = data.length > 5 ? data[5] : "N/A";
                String status = data.length > 6 ? data[6] : "Paid";

                model.addRow(new Object[]{
                    customer,
                    room,
                    category,
                    amount,
                    checkIn,
                    checkOut,
                    status.equals("Paid") ? "🟢 Paid" : "🟡 Pending"
                });
            }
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