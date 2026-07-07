import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;

public class CancelFrame extends JFrame implements ActionListener {

    private JTextField roomField;
    private JButton cancelButton;

    public CancelFrame() {

        setTitle("Cancel Booking");
        setSize(400, 320);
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

        
        JLabel titleLabel = new JLabel("Cancel Booking");
        Theme.styleTitleLabel(titleLabel);
        titleLabel.setForeground(Theme.DANGER);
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

        
        cancelButton = new Theme.FlatButton("Cancel Booking", Theme.DANGER, Theme.DANGER_HOVER);
        cancelButton.addActionListener(this);
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        gbc.weightx = 1.0;
        gbc.insets = new Insets(15, 10, 10, 10);
        cardPanel.add(cancelButton, gbc);

        container.add(cardPanel, BorderLayout.CENTER);
        add(container);

        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {

        int roomNo;

        try {
            roomNo = Integer.parseInt(roomField.getText());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Enter a valid room number.");
            return;
        }

        Room room = Hotel.getRoom(roomNo);

        if (room == null) {
            JOptionPane.showMessageDialog(this, "Room not found.");
            return;
        }

        if (room.isAvailable()) {
            JOptionPane.showMessageDialog(this, "This room is not booked.");
            return;
        }

        Hotel.cancelBooking(roomNo);

        JOptionPane.showMessageDialog(this,
                "Booking cancelled successfully!");

        dispose();
    }

}