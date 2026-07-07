import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;

public class PaymentFrame extends JFrame implements ActionListener {

    JTextField roomField;
    JTextField amountField;
    JButton payButton;

    public PaymentFrame() {

        setTitle("Payment Process");
        setSize(400, 380);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        Theme.styleFrame(this);

        JPanel container = new JPanel(new BorderLayout());
        container.setBorder(new EmptyBorder(25, 25, 25, 25));
        container.setBackground(Theme.BG_COLOR);

        JPanel cardPanel = new JPanel();
        Theme.styleCardPanel(cardPanel);
        cardPanel.setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        
        JLabel titleLabel = new JLabel("Process Payment");
        Theme.styleTitleLabel(titleLabel);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        cardPanel.add(titleLabel, gbc);

        
        gbc.gridy = 1;
        cardPanel.add(Box.createVerticalStrut(5), gbc);

        
        JLabel roomLabel = new JLabel("Room Number");
        Theme.styleLabel(roomLabel);
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        gbc.weightx = 0.0;
        cardPanel.add(roomLabel, gbc);

        roomField = new JTextField(15);
        Theme.styleTextField(roomField);
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        cardPanel.add(roomField, gbc);

        
        JLabel amountLabel = new JLabel("Enter Amount");
        Theme.styleLabel(amountLabel);
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 1;
        gbc.weightx = 0.0;
        cardPanel.add(amountLabel, gbc);

        amountField = new JTextField(15);
        Theme.styleTextField(amountField);
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        cardPanel.add(amountField, gbc);

        
        payButton = new Theme.FlatButton("💳  Pay Now", Theme.PRIMARY, Theme.PRIMARY_HOVER);
        payButton.addActionListener(this);
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        gbc.weightx = 1.0;
        gbc.insets = new Insets(15, 10, 10, 10);
        cardPanel.add(payButton, gbc);

        container.add(cardPanel, BorderLayout.CENTER);
        add(container);

        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String roomText = roomField.getText();
        String amountText = amountField.getText();

        if (roomText.isEmpty() || amountText.isEmpty()) {

            JOptionPane.showMessageDialog(this, "Please fill in all fields.");
            return;

        }

        int roomNo;
        double amount;

        try {
            roomNo = Integer.parseInt(roomText);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid numeric room number.");
            return;
        }

        try {
            amount = Double.parseDouble(amountText);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid numeric amount.");
            return;
        }

        Booking booking = Hotel.getBooking(roomNo);

        if (booking == null) {
            JOptionPane.showMessageDialog(this, "No active booking found for Room " + roomNo);
            return;
        }

        if (booking.getPaymentStatus().equalsIgnoreCase("Paid")) {
            JOptionPane.showMessageDialog(this, "Booking for Room " + roomNo + " is already Paid.");
            return;
        }

        
        booking.setPaymentStatus("Paid");
        
        
        FileManager.saveBookings(Hotel.getBookings());

        JOptionPane.showMessageDialog(this,
                "Payment of ₹" + amount + " Successful!\nBooking status updated to Paid.");

        dispose();

    }

}