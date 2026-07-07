import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;
public class LoginFrame extends JFrame implements ActionListener {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;

    public LoginFrame() {
        setTitle("Stock Trading Platform - Login");
        setSize(450, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        Theme.styleFrame(this);

        JPanel container = new JPanel(new BorderLayout());
        container.setBorder(new EmptyBorder(30, 30, 30, 30));
        container.setBackground(Theme.BG_COLOR);

        JPanel cardPanel = new JPanel();
        Theme.styleCardPanel(cardPanel);
        cardPanel.setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel title = new JLabel("Stock Trading Platform", SwingConstants.CENTER);
        Theme.styleTitleLabel(title);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        cardPanel.add(title, gbc);

        gbc.gridy = 1;
        cardPanel.add(Box.createVerticalStrut(10), gbc);

        JLabel userLabel = new JLabel("Username");
        Theme.styleLabel(userLabel);
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        gbc.weightx = 0.0;
        cardPanel.add(userLabel, gbc);

        usernameField = new JTextField(15);
        Theme.styleTextField(usernameField);
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        cardPanel.add(usernameField, gbc);

        JLabel passLabel = new JLabel("Password");
        Theme.styleLabel(passLabel);
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.weightx = 0.0;
        cardPanel.add(passLabel, gbc);

        passwordField = new JPasswordField(15);
        passwordField.setFont(Theme.FONT_BODY);
        passwordField.setBackground(Theme.CARD_BG);
        passwordField.setForeground(Theme.TEXT_DARK);
        passwordField.setCaretColor(Theme.PRIMARY);
        passwordField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Theme.BORDER_COLOR, 1, true),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        cardPanel.add(passwordField, gbc);

        loginButton = new Theme.FlatButton("Login", Theme.PRIMARY, Theme.PRIMARY_HOVER);
        loginButton.addActionListener(this);
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        gbc.weightx = 1.0;
        gbc.insets = new Insets(20, 10, 10, 10);
        cardPanel.add(loginButton, gbc);

        container.add(cardPanel, BorderLayout.CENTER);
        add(container);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String user = usernameField.getText();
        String pass = String.valueOf(passwordField.getPassword());

        if (user.equals("admin") && pass.equals("admin")) {
            JOptionPane.showMessageDialog(this, "Login Successful");
            
            User sessionUser = new User("admin", "admin", 10000.0);
            FileManager.loadPortfolio(sessionUser);
            User.setCurrentUser(sessionUser);

            dispose();
            new Dashboard();
        } else {
            JOptionPane.showMessageDialog(this, "Invalid Username or Password");
        }
    }
}
