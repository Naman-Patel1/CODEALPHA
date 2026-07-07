import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;

public class Dashboard extends JFrame implements ActionListener {

    JButton searchButton;
    JButton bookingButton;
    JButton paymentButton;
    JButton cancelButton;
    JButton viewButton;
    JButton logoutButton;

    public Dashboard() {

        setTitle("Hotel Dashboard");
        setSize(600, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        Theme.styleFrame(this);

        
        JPanel container = new JPanel(new BorderLayout(20, 20));
        container.setBorder(new EmptyBorder(25, 25, 25, 25));
        container.setBackground(Theme.BG_COLOR);

        
        JPanel headerPanel = new JPanel();
        headerPanel.setLayout(new BoxLayout(headerPanel, BoxLayout.Y_AXIS));
        headerPanel.setBackground(Theme.BG_COLOR);

        JLabel title = new JLabel("Hotel Reservation System");
        Theme.styleTitleLabel(title);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("Welcome to your Admin Dashboard");
        subtitle.setFont(Theme.FONT_BODY);
        subtitle.setForeground(Theme.TEXT_MUTED);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        headerPanel.add(title);
        headerPanel.add(Box.createVerticalStrut(5));
        headerPanel.add(subtitle);

        
        JPanel gridPanel = new JPanel(new GridLayout(3, 2, 15, 15));
        gridPanel.setBackground(Theme.BG_COLOR);

        searchButton = new Theme.FlatButton("🔍  Search Rooms", Theme.PRIMARY, Theme.PRIMARY_HOVER);
        bookingButton = new Theme.FlatButton("🔑  Book Room", Theme.PRIMARY, Theme.PRIMARY_HOVER);
        paymentButton = new Theme.FlatButton("💳  Payment", Theme.PRIMARY, Theme.PRIMARY_HOVER);
        cancelButton = new Theme.FlatButton("❌  Cancel Booking", Theme.PRIMARY, Theme.PRIMARY_HOVER);
        viewButton = new Theme.FlatButton("📋  View Bookings", Theme.PRIMARY, Theme.PRIMARY_HOVER);
        logoutButton = new Theme.FlatButton("🚪  Logout", Theme.DANGER, Theme.DANGER_HOVER);

        
        searchButton.addActionListener(this);
        bookingButton.addActionListener(this);
        paymentButton.addActionListener(this);
        cancelButton.addActionListener(this);
        viewButton.addActionListener(this);
        logoutButton.addActionListener(this);

        
        gridPanel.add(searchButton);
        gridPanel.add(bookingButton);
        gridPanel.add(paymentButton);
        gridPanel.add(cancelButton);
        gridPanel.add(viewButton);
        gridPanel.add(logoutButton);

        container.add(headerPanel, BorderLayout.NORTH);
        container.add(gridPanel, BorderLayout.CENTER);
        add(container);

        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if(e.getSource()==searchButton){

            new SearchFrame();

        }

        else if(e.getSource()==bookingButton){

            new BookingFrame();

        }

        else if(e.getSource()==paymentButton){

            new PaymentFrame();

        }

        else if(e.getSource()==cancelButton){

            new CancelFrame();

        }

        else if(e.getSource()==viewButton){

            new ViewBookingFrame();

        }

        else if(e.getSource()==logoutButton){

            dispose();
            new LoginFrame();

        }

    }

}