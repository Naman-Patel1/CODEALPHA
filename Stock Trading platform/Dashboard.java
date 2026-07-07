import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;
public class Dashboard extends JFrame implements ActionListener {
    private JButton marketButton;
    private JButton buyButton;
    private JButton sellButton;
    private JButton portfolioButton;
    private JButton historyButton;
    private JButton logoutButton;

    private JLabel cashValLabel;
    private JLabel portfolioValLabel;
    private JLabel netWorthValLabel;
    private JLabel pnlValLabel;
    private Timer refreshTimer;

    public Dashboard() {
        setTitle("Stock Trading Console");
        setSize(750, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        Theme.styleFrame(this);

        JPanel container = new JPanel(new BorderLayout(20, 20));
        container.setBorder(new EmptyBorder(25, 25, 25, 25));
        container.setBackground(Theme.BG_COLOR);

        JPanel headerPanel = new JPanel();
        headerPanel.setLayout(new BoxLayout(headerPanel, BoxLayout.Y_AXIS));
        headerPanel.setBackground(Theme.BG_COLOR);

        JLabel title = new JLabel("Stock Trading Dashboard");
        Theme.styleTitleLabel(title);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("Real-time Trading & Portfolio Analytics Console");
        subtitle.setFont(Theme.FONT_BODY);
        subtitle.setForeground(Theme.TEXT_MUTED);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        headerPanel.add(title);
        headerPanel.add(Box.createVerticalStrut(5));
        headerPanel.add(subtitle);

        JPanel statsPanel = new JPanel(new GridLayout(1, 4, 15, 15));
        statsPanel.setBackground(Theme.BG_COLOR);

        cashValLabel = new JLabel("$0.00", SwingConstants.CENTER);
        portfolioValLabel = new JLabel("$0.00", SwingConstants.CENTER);
        netWorthValLabel = new JLabel("$0.00", SwingConstants.CENTER);
        pnlValLabel = new JLabel("$0.00", SwingConstants.CENTER);

        statsPanel.add(createCard("Available Cash", cashValLabel, Theme.PRIMARY));
        statsPanel.add(createCard("Portfolio Value", portfolioValLabel, new Color(79, 70, 229)));
        statsPanel.add(createCard("Total Net Worth", netWorthValLabel, new Color(16, 185, 129)));
        statsPanel.add(createCard("Unrealized P&L", pnlValLabel, Theme.DANGER));

        JPanel gridPanel = new JPanel(new GridLayout(3, 2, 15, 15));
        gridPanel.setBackground(Theme.BG_COLOR);

        marketButton = new Theme.FlatButton("📈  Market Watch", Theme.PRIMARY, Theme.PRIMARY_HOVER);
        buyButton = new Theme.FlatButton("💰  Buy Stocks", Theme.PRIMARY, Theme.PRIMARY_HOVER);
        sellButton = new Theme.FlatButton("💼  Sell Stocks", Theme.PRIMARY, Theme.PRIMARY_HOVER);
        portfolioButton = new Theme.FlatButton("📊  My Portfolio", Theme.PRIMARY, Theme.PRIMARY_HOVER);
        historyButton = new Theme.FlatButton("📋  Transaction Ledger", Theme.PRIMARY, Theme.PRIMARY_HOVER);
        logoutButton = new Theme.FlatButton("🚪  Sign Out", Theme.DANGER, Theme.DANGER_HOVER);

        marketButton.addActionListener(this);
        buyButton.addActionListener(this);
        sellButton.addActionListener(this);
        portfolioButton.addActionListener(this);
        historyButton.addActionListener(this);
        logoutButton.addActionListener(this);

        gridPanel.add(marketButton);
        gridPanel.add(portfolioButton);
        gridPanel.add(buyButton);
        gridPanel.add(sellButton);
        gridPanel.add(historyButton);
        gridPanel.add(logoutButton);

        container.add(headerPanel, BorderLayout.NORTH);
        container.add(statsPanel, BorderLayout.CENTER);
        
        JPanel centerBottomWrapper = new JPanel(new BorderLayout(20, 20));
        centerBottomWrapper.setBackground(Theme.BG_COLOR);
        centerBottomWrapper.add(gridPanel, BorderLayout.CENTER);
        container.add(centerBottomWrapper, BorderLayout.SOUTH);

        add(container);

        updateDashboardStats();

        refreshTimer = new Timer(3000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateDashboardStats();
            }
        });
        refreshTimer.start();

        setVisible(true);
    }

    private JPanel createCard(String titleText, JLabel valueLabel, Color valueColor) {
        JPanel card = new JPanel(new BorderLayout(5, 5));
        Theme.styleCardPanel(card);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Theme.BORDER_COLOR, 1, true),
            BorderFactory.createEmptyBorder(12, 12, 12, 12)
        ));

        JLabel titleLabel = new JLabel(titleText, SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        titleLabel.setForeground(Theme.TEXT_MUTED);

        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        valueLabel.setForeground(valueColor);

        card.add(titleLabel, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);
        return card;
    }

    private void updateDashboardStats() {
        User user = User.getCurrentUser();
        if (user == null) return;

        double cash = user.getBalance();
        double pValue = PortfolioManager.getPortfolioValue(user);
        double netWorth = PortfolioManager.getNetWorth(user);
        double pnl = PortfolioManager.getUnrealizedPnL(user);

        cashValLabel.setText(String.format("$%.2f", cash));
        portfolioValLabel.setText(String.format("$%.2f", pValue));
        netWorthValLabel.setText(String.format("$%.2f", netWorth));

        if (pnl > 0) {
            pnlValLabel.setText(String.format("+$%.2f", pnl));
            pnlValLabel.setForeground(new Color(16, 185, 129));
        } else if (pnl < 0) {
            pnlValLabel.setText(String.format("-$%.2f", Math.abs(pnl)));
            pnlValLabel.setForeground(Theme.DANGER);
        } else {
            pnlValLabel.setText("$0.00");
            pnlValLabel.setForeground(Theme.TEXT_MUTED);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == marketButton) {
            new MarketFrame();
        } else if (e.getSource() == buyButton) {
            new BuyStockFrame();
        } else if (e.getSource() == sellButton) {
            new SellStockFrame();
        } else if (e.getSource() == portfolioButton) {
            new PortfolioFrame();
        } else if (e.getSource() == historyButton) {
            new TransactionHistoryFrame();
        } else if (e.getSource() == logoutButton) {
            refreshTimer.stop();
            dispose();
            new LoginFrame();
        }
    }
}
