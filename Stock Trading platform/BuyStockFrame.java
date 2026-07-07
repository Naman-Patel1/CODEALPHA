import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.awt.event.*;
public class BuyStockFrame extends JFrame implements ActionListener {
    private JComboBox<String> symbolCombo;
    private JLabel priceLabel;
    private JLabel cashLabel;
    private JTextField quantityField;
    private JLabel costLabel;
    private JButton buyButton;
    private Timer refreshTimer;

    public BuyStockFrame() {
        setTitle("Buy Securities");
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

        JLabel titleLabel = new JLabel("Buy Securities");
        Theme.styleTitleLabel(titleLabel);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        cardPanel.add(titleLabel, gbc);

        gbc.gridy = 1;
        cardPanel.add(Box.createVerticalStrut(5), gbc);

        JLabel symLabel = new JLabel("Ticker Symbol");
        Theme.styleLabel(symLabel);
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        gbc.weightx = 0.0;
        cardPanel.add(symLabel, gbc);

        symbolCombo = new JComboBox<>();
        symbolCombo.setFont(Theme.FONT_BODY);
        symbolCombo.setBackground(Theme.CARD_BG);
        symbolCombo.setForeground(Theme.TEXT_DARK);
        for (Stock s : Market.getStocks()) {
            symbolCombo.addItem(s.getSymbol());
        }
        symbolCombo.addActionListener(this);
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        cardPanel.add(symbolCombo, gbc);

        JLabel prLabel = new JLabel("Current Price");
        Theme.styleLabel(prLabel);
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.weightx = 0.0;
        cardPanel.add(prLabel, gbc);

        priceLabel = new JLabel("$0.00");
        priceLabel.setFont(Theme.FONT_BODY);
        priceLabel.setForeground(Theme.TEXT_DARK);
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        cardPanel.add(priceLabel, gbc);

        JLabel avLabel = new JLabel("Available Cash");
        Theme.styleLabel(avLabel);
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.weightx = 0.0;
        cardPanel.add(avLabel, gbc);

        cashLabel = new JLabel("$0.00");
        cashLabel.setFont(Theme.FONT_BODY);
        cashLabel.setForeground(new Color(16, 185, 129));
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        cardPanel.add(cashLabel, gbc);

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

        JLabel estLabel = new JLabel("Estimated Cost");
        Theme.styleLabel(estLabel);
        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.weightx = 0.0;
        cardPanel.add(estLabel, gbc);

        costLabel = new JLabel("$0.00");
        costLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        costLabel.setForeground(Theme.PRIMARY);
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        cardPanel.add(costLabel, gbc);

        buyButton = new Theme.FlatButton("💰  Confirm Purchase", Theme.PRIMARY, Theme.PRIMARY_HOVER);
        buyButton.addActionListener(this);
        gbc.gridx = 0;
        gbc.gridy = 7;
        gbc.gridwidth = 2;
        gbc.weightx = 1.0;
        gbc.insets = new Insets(15, 10, 10, 10);
        cardPanel.add(buyButton, gbc);

        quantityField.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { updateEstimatedCost(); }
            public void removeUpdate(DocumentEvent e) { updateEstimatedCost(); }
            public void changedUpdate(DocumentEvent e) { updateEstimatedCost(); }
        });

        updateEstimatedCost();
        updateCashAvailable();

        container.add(cardPanel, BorderLayout.CENTER);
        add(container);

        refreshTimer = new Timer(3000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateEstimatedCost();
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

    private void updateCashAvailable() {
        User user = User.getCurrentUser();
        if (user != null) {
            cashLabel.setText("$" + String.format("%.2f", user.getBalance()));
        }
    }

    private void updateEstimatedCost() {
        String symbol = (String) symbolCombo.getSelectedItem();
        Stock stock = Market.getStock(symbol);
        if (stock == null) return;

        priceLabel.setText("$" + String.format("%.2f", stock.getPrice()));

        String qtyText = quantityField.getText().trim();
        if (qtyText.isEmpty()) {
            costLabel.setText("$0.00");
            return;
        }

        try {
            int qty = Integer.parseInt(qtyText);
            if (qty < 0) throw new NumberFormatException();
            double total = stock.getPrice() * qty;
            costLabel.setText("$" + String.format("%.2f", total));
        } catch (NumberFormatException e) {
            costLabel.setText("Invalid Qty");
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == symbolCombo) {
            updateEstimatedCost();
        } else if (e.getSource() == buyButton) {
            String symbol = (String) symbolCombo.getSelectedItem();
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

            boolean success = TradingService.buyStock(user, symbol, qty);
            if (success) {
                JOptionPane.showMessageDialog(this, "Successfully purchased " + qty + " shares of " + symbol + "!");
                updateCashAvailable();
                quantityField.setText("");
                updateEstimatedCost();
            } else {
                JOptionPane.showMessageDialog(this, "Insufficient funds or invalid transaction.");
            }
        }
    }
}
