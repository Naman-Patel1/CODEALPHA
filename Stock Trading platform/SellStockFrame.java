import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.awt.event.*;
import java.util.Map;
public class SellStockFrame extends JFrame implements ActionListener {
    private JComboBox<String> symbolCombo;
    private JLabel priceLabel;
    private JLabel ownedLabel;
    private JTextField quantityField;
    private JLabel proceedsLabel;
    private JButton sellButton;
    private Timer refreshTimer;

    public SellStockFrame() {
        setTitle("Sell Securities");
        setSize(400, 420);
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

        JLabel titleLabel = new JLabel("Sell Securities");
        Theme.styleTitleLabel(titleLabel);
        titleLabel.setForeground(Theme.DANGER);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        cardPanel.add(titleLabel, gbc);

        gbc.gridy = 1;
        cardPanel.add(Box.createVerticalStrut(5), gbc);

        JLabel symLabel = new JLabel("Owned Symbol");
        Theme.styleLabel(symLabel);
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        gbc.weightx = 0.0;
        cardPanel.add(symLabel, gbc);

        symbolCombo = new JComboBox<>();
        symbolCombo.setFont(Theme.FONT_BODY);
        symbolCombo.setBackground(Theme.CARD_BG);
        symbolCombo.setForeground(Theme.TEXT_DARK);
        
        populateOwnedStocks();
        
        symbolCombo.addActionListener(this);
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        cardPanel.add(symbolCombo, gbc);

        JLabel owLabel = new JLabel("Shares Owned");
        Theme.styleLabel(owLabel);
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.weightx = 0.0;
        cardPanel.add(owLabel, gbc);

        ownedLabel = new JLabel("0");
        ownedLabel.setFont(Theme.FONT_BODY);
        ownedLabel.setForeground(Theme.TEXT_DARK);
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        cardPanel.add(ownedLabel, gbc);

        JLabel prLabel = new JLabel("Current Price");
        Theme.styleLabel(prLabel);
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.weightx = 0.0;
        cardPanel.add(prLabel, gbc);

        priceLabel = new JLabel("$0.00");
        priceLabel.setFont(Theme.FONT_BODY);
        priceLabel.setForeground(Theme.TEXT_DARK);
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        cardPanel.add(priceLabel, gbc);

        JLabel qtyLabel = new JLabel("Quantity");
        Theme.styleLabel(qtyLabel);
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.weightx = 0.0;
        cardPanel.add(qtyLabel, gbc);

        quantityField = new JTextField();
        Theme.styleTextField(quantityField);
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        cardPanel.add(quantityField, gbc);

        JLabel estLabel = new JLabel("Est. Proceeds");
        Theme.styleLabel(estLabel);
        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.weightx = 0.0;
        cardPanel.add(estLabel, gbc);

        proceedsLabel = new JLabel("$0.00");
        proceedsLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        proceedsLabel.setForeground(new Color(16, 185, 129));
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        cardPanel.add(proceedsLabel, gbc);

        sellButton = new Theme.FlatButton("💼  Confirm Sale", Theme.DANGER, Theme.DANGER_HOVER);
        sellButton.addActionListener(this);
        gbc.gridx = 0;
        gbc.gridy = 7;
        gbc.gridwidth = 2;
        gbc.weightx = 1.0;
        gbc.insets = new Insets(15, 10, 10, 10);
        cardPanel.add(sellButton, gbc);

        quantityField.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { updateEstimatedProceeds(); }
            public void removeUpdate(DocumentEvent e) { updateEstimatedProceeds(); }
            public void changedUpdate(DocumentEvent e) { updateEstimatedProceeds(); }
        });

        updateEstimatedProceeds();

        container.add(cardPanel, BorderLayout.CENTER);
        add(container);

        refreshTimer = new Timer(3000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateEstimatedProceeds();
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

    private void populateOwnedStocks() {
        symbolCombo.removeAllItems();
        User user = User.getCurrentUser();
        if (user != null) {
            for (Map.Entry<String, Integer> entry : user.getPortfolio().getShares().entrySet()) {
                if (entry.getValue() > 0) {
                    symbolCombo.addItem(entry.getKey());
                }
            }
        }
    }

    private void updateEstimatedProceeds() {
        String symbol = (String) symbolCombo.getSelectedItem();
        if (symbol == null) {
            ownedLabel.setText("0");
            priceLabel.setText("$0.00");
            proceedsLabel.setText("$0.00");
            return;
        }

        User user = User.getCurrentUser();
        Stock stock = Market.getStock(symbol);
        if (stock == null || user == null) return;

        int ownedQty = user.getPortfolio().getQuantity(symbol);
        ownedLabel.setText(String.valueOf(ownedQty));
        priceLabel.setText("$" + String.format("%.2f", stock.getPrice()));

        String qtyText = quantityField.getText().trim();
        if (qtyText.isEmpty()) {
            proceedsLabel.setText("$0.00");
            return;
        }

        try {
            int qty = Integer.parseInt(qtyText);
            if (qty < 0) throw new NumberFormatException();
            double total = stock.getPrice() * qty;
            proceedsLabel.setText("$" + String.format("%.2f", total));
        } catch (NumberFormatException e) {
            proceedsLabel.setText("Invalid Qty");
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == symbolCombo) {
            updateEstimatedProceeds();
        } else if (e.getSource() == sellButton) {
            String symbol = (String) symbolCombo.getSelectedItem();
            if (symbol == null) {
                JOptionPane.showMessageDialog(this, "No stocks selected.");
                return;
            }

            String qtyText = quantityField.getText().trim();
            if (qtyText.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter a quantity.");
                return;
            }

            int qty;
            try {
                qty = Integer.parseInt(qtyText);
                if (qty <= 0) throw new NumberFormatException();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Please enter a valid positive integer quantity.");
                return;
            }

            User user = User.getCurrentUser();
            if (user == null) return;

            boolean success = TradingService.sellStock(user, symbol, qty);
            if (success) {
                JOptionPane.showMessageDialog(this, "Successfully sold " + qty + " shares of " + symbol + "!");
                populateOwnedStocks();
                quantityField.setText("");
                updateEstimatedProceeds();
            } else {
                JOptionPane.showMessageDialog(this, "Insufficient owned shares or invalid transaction.");
            }
        }
    }
}
