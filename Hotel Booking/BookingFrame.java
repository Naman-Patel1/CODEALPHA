import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;

public class BookingFrame extends JFrame implements ActionListener {

    JTextField nameField;
    JTextField roomField;
    JButton bookButton;

    public BookingFrame() {

        setTitle("Book Room");
        setSize(400, 350);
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

        
        JLabel titleLabel = new JLabel("Book a Room");
        Theme.styleTitleLabel(titleLabel);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        cardPanel.add(titleLabel, gbc);

        
        gbc.gridy = 1;
        cardPanel.add(Box.createVerticalStrut(5), gbc);

        
        JLabel nameLabel = new JLabel("Customer Name");
        Theme.styleLabel(nameLabel);
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        gbc.weightx = 0.0;
        cardPanel.add(nameLabel, gbc);

        nameField = new JTextField(15);
        Theme.styleTextField(nameField);
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        cardPanel.add(nameField, gbc);

        
        JLabel roomLabel = new JLabel("Room Number");
        Theme.styleLabel(roomLabel);
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.weightx = 0.0;
        cardPanel.add(roomLabel, gbc);

        roomField = new JTextField(15);
        Theme.styleTextField(roomField);
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        cardPanel.add(roomField, gbc);

        
        bookButton = new Theme.FlatButton("Book Room", Theme.PRIMARY, Theme.PRIMARY_HOVER);
        bookButton.addActionListener(this);
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        gbc.weightx = 1.0;
        gbc.insets = new Insets(15, 10, 10, 10);
        cardPanel.add(bookButton, gbc);

        container.add(cardPanel, BorderLayout.CENTER);
        add(container);

        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String name = nameField.getText();
        int roomNo;

        try {

            roomNo = Integer.parseInt(roomField.getText());

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(this, "Invalid Room Number");
            return;

        }

        Room room = Hotel.getRoom(roomNo);

        if (room == null) {

            JOptionPane.showMessageDialog(this, "Room Not Found");
            return;

        }

        if (!room.isAvailable()) {

            JOptionPane.showMessageDialog(this, "Room Already Booked");
            return;

        }

        room.setAvailable(false);

        Booking booking = new Booking(
                name,
                room.getRoomNumber(),
                room.getCategory(),
                room.getPrice()
        );

        Hotel.addBooking(booking);

        JOptionPane.showMessageDialog(this,
                "Room Booked Successfully!\nAmount: ₹" + room.getPrice());

        dispose();

    }

}