import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

class Student {
    String name;
    double grade;

    Student(String name, double grade) {
        this.name = name;
        this.grade = grade;
    }
}

public class StudentGradeTrackerGUI extends JFrame implements ActionListener {

    
    private static final Color BG_COLOR = new Color(241, 245, 249);
    private static final Color CARD_BG = Color.WHITE;
    private static final Color PRIMARY = new Color(37, 99, 235);
    private static final Color PRIMARY_HOVER = new Color(29, 78, 216);
    private static final Color DANGER = new Color(225, 29, 72);
    private static final Color DANGER_HOVER = new Color(190, 18, 60);
    private static final Color TEXT_DARK = new Color(15, 23, 42);
    private static final Color TEXT_MUTED = new Color(100, 116, 139);
    private static final Color BORDER_COLOR = new Color(226, 232, 240);

    
    private static final Font FONT_TITLE = new Font("Segoe UI", Font.BOLD, 22);
    private static final Font FONT_SUBTITLE = new Font("Segoe UI", Font.PLAIN, 14);
    private static final Font FONT_BODY = new Font("Segoe UI", Font.PLAIN, 14);
    private static final Font FONT_HEADER = new Font("Segoe UI", Font.BOLD, 14);

    
    JTextField nameField, gradeField;
    JTable table;
    DefaultTableModel tableModel;
    JButton addButton, clearButton;
    
    
    JLabel avgValLabel, highValLabel, lowValLabel;

    ArrayList<Student> students = new ArrayList<>();

    public StudentGradeTrackerGUI() {

        
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            
        }

        setTitle("Student Grade Tracker");
        setSize(900, 600);
        setMinimumSize(new Dimension(800, 550));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(BG_COLOR);

        
        JPanel container = new JPanel(new BorderLayout(20, 20));
        container.setBorder(new EmptyBorder(20, 20, 20, 20));
        container.setBackground(BG_COLOR);

        
        JPanel headerPanel = new JPanel();
        headerPanel.setLayout(new BoxLayout(headerPanel, BoxLayout.Y_AXIS));
        headerPanel.setBackground(BG_COLOR);

        JLabel titleLabel = new JLabel("🎓 Student Grade Tracker");
        titleLabel.setFont(FONT_TITLE);
        titleLabel.setForeground(PRIMARY);

        JLabel subtitleLabel = new JLabel("Manage student records and monitor performance metrics in real-time.");
        subtitleLabel.setFont(FONT_SUBTITLE);
        subtitleLabel.setForeground(TEXT_MUTED);

        headerPanel.add(titleLabel);
        headerPanel.add(Box.createVerticalStrut(4));
        headerPanel.add(subtitleLabel);
        container.add(headerPanel, BorderLayout.NORTH);

        
        JPanel bodyPanel = new JPanel(new BorderLayout(20, 20));
        bodyPanel.setBackground(BG_COLOR);

        
        JPanel leftPanel = new JPanel(new BorderLayout());
        leftPanel.setPreferredSize(new Dimension(300, 0));
        leftPanel.setBackground(BG_COLOR);

        JPanel formCard = new JPanel();
        formCard.setBackground(CARD_BG);
        formCard.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(BORDER_COLOR, 1, true),
            new EmptyBorder(25, 20, 25, 20)
        ));
        formCard.setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(8, 8, 8, 8);

        
        JLabel formTitle = new JLabel("Add New Student");
        formTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        formTitle.setForeground(TEXT_DARK);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        formCard.add(formTitle, gbc);

        gbc.gridy = 1;
        formCard.add(Box.createVerticalStrut(10), gbc);

        
        JLabel nameLabel = new JLabel("Student Name");
        nameLabel.setFont(FONT_BODY);
        nameLabel.setForeground(TEXT_DARK);
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        formCard.add(nameLabel, gbc);

        nameField = new JTextField();
        styleTextField(nameField);
        gbc.gridy = 3;
        gbc.weightx = 1.0;
        formCard.add(nameField, gbc);

        
        JLabel gradeLabel = new JLabel("Grade (0 - 100)");
        gradeLabel.setFont(FONT_BODY);
        gradeLabel.setForeground(TEXT_DARK);
        gbc.gridy = 4;
        formCard.add(gradeLabel, gbc);

        gradeField = new JTextField();
        styleTextField(gradeField);
        gbc.gridy = 5;
        formCard.add(gradeField, gbc);

        gbc.gridy = 6;
        formCard.add(Box.createVerticalStrut(15), gbc);

        
        addButton = new FlatButton("Add Student", PRIMARY, PRIMARY_HOVER);
        addButton.addActionListener(this);
        gbc.gridy = 7;
        formCard.add(addButton, gbc);

        
        clearButton = new FlatButton("Clear All Records", DANGER, DANGER_HOVER);
        clearButton.addActionListener(this);
        gbc.gridy = 8;
        gbc.insets = new Insets(15, 8, 8, 8);
        formCard.add(clearButton, gbc);

        leftPanel.add(formCard, BorderLayout.NORTH);
        bodyPanel.add(leftPanel, BorderLayout.WEST);

        
        JPanel rightPanel = new JPanel(new BorderLayout(20, 20));
        rightPanel.setBackground(BG_COLOR);

        
        JPanel tableCard = new JPanel(new BorderLayout());
        tableCard.setBackground(CARD_BG);
        tableCard.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(BORDER_COLOR, 1, true),
            new EmptyBorder(15, 15, 15, 15)
        ));

        String[] columns = {"Student Name", "Grade"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(tableModel);
        table.setFont(FONT_BODY);
        table.setRowHeight(30);
        table.setGridColor(BORDER_COLOR);
        table.setSelectionBackground(new Color(219, 234, 254));
        table.setSelectionForeground(TEXT_DARK);

        table.getTableHeader().setDefaultRenderer(new javax.swing.table.DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                JLabel label = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                label.setBackground(PRIMARY);
                label.setForeground(Color.WHITE);
                label.setFont(FONT_HEADER);
                label.setHorizontalAlignment(SwingConstants.CENTER);
                label.setBorder(BorderFactory.createEmptyBorder(8, 5, 8, 5));
                return label;
            }
        });
        table.getTableHeader().setReorderingAllowed(false);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.getViewport().setBackground(Color.WHITE);
        scrollPane.setBorder(BorderFactory.createLineBorder(BORDER_COLOR));
        tableCard.add(scrollPane, BorderLayout.CENTER);
        rightPanel.add(tableCard, BorderLayout.CENTER);

        
        JPanel statsPanel = new JPanel(new GridLayout(1, 3, 15, 15));
        statsPanel.setBackground(BG_COLOR);

        
        JPanel avgCard = createStatCard("Average Score", "N/A", PRIMARY);
        avgValLabel = (JLabel) avgCard.getClientProperty("valueLabel");
        
        
        JPanel highCard = createStatCard("Highest Score", "N/A", new Color(16, 185, 129)); 
        highValLabel = (JLabel) highCard.getClientProperty("valueLabel");
        
        
        JPanel lowCard = createStatCard("Lowest Score", "N/A", DANGER);
        lowValLabel = (JLabel) lowCard.getClientProperty("valueLabel");

        statsPanel.add(avgCard);
        statsPanel.add(highCard);
        statsPanel.add(lowCard);
        rightPanel.add(statsPanel, BorderLayout.SOUTH);

        bodyPanel.add(rightPanel, BorderLayout.CENTER);
        container.add(bodyPanel, BorderLayout.CENTER);

        add(container);
        setVisible(true);
    }

    private void styleTextField(JTextField tf) {
        tf.setFont(FONT_BODY);
        tf.setBackground(CARD_BG);
        tf.setForeground(TEXT_DARK);
        tf.setCaretColor(PRIMARY);
        tf.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(BORDER_COLOR, 1, true),
            new EmptyBorder(8, 12, 8, 12)
        ));
    }

    private JPanel createStatCard(String titleText, String initialVal, Color accentColor) {
        JPanel card = new JPanel(new BorderLayout(5, 5));
        card.setBackground(CARD_BG);
        card.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(BORDER_COLOR, 1, true),
            new EmptyBorder(15, 15, 15, 15)
        ));

        JLabel titleLabel = new JLabel(titleText);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        titleLabel.setForeground(TEXT_MUTED);

        JLabel valueLabel = new JLabel(initialVal);
        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        valueLabel.setForeground(accentColor);

        card.add(titleLabel, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);
        card.putClientProperty("valueLabel", valueLabel);

        return card;
    }

    private void updateStatistics() {
        if (students.isEmpty()) {
            avgValLabel.setText("N/A");
            highValLabel.setText("N/A");
            lowValLabel.setText("N/A");
            return;
        }

        double total = 0;
        double highest = students.get(0).grade;
        double lowest = students.get(0).grade;

        for (Student s : students) {
            total += s.grade;
            if (s.grade > highest) {
                highest = s.grade;
            }
            if (s.grade < lowest) {
                lowest = s.grade;
            }
        }

        double average = total / students.size();

        avgValLabel.setText(String.format("%.2f", average));
        highValLabel.setText(String.format("%.2f", highest));
        lowValLabel.setText(String.format("%.2f", lowest));
    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == addButton) {

            String name = nameField.getText().trim();
            String gradeText = gradeField.getText().trim();

            if (name.isEmpty() || gradeText.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill in all fields.");
                return;
            }

            double grade;
            try {
                grade = Double.parseDouble(gradeText);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Please enter a valid numeric grade.");
                return;
            }

            if (grade < 0 || grade > 100) {
                JOptionPane.showMessageDialog(this, "Grade must be between 0 and 100.");
                return;
            }

            
            Student student = new Student(name, grade);
            students.add(student);
            tableModel.addRow(new Object[]{name, String.format("%.2f", grade)});

            
            updateStatistics();

            
            nameField.setText("");
            gradeField.setText("");

            JOptionPane.showMessageDialog(this, "Student Added Successfully!");

        } else if (e.getSource() == clearButton) {

            if (students.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No records to clear.");
                return;
            }

            int confirm = JOptionPane.showConfirmDialog(
                this, 
                "Are you sure you want to clear all student records?", 
                "Confirm Clear", 
                JOptionPane.YES_NO_OPTION
            );

            if (confirm == JOptionPane.YES_OPTION) {
                students.clear();
                tableModel.setRowCount(0);
                updateStatistics();
                nameField.setText("");
                gradeField.setText("");
                JOptionPane.showMessageDialog(this, "All Records Cleared!");
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new StudentGradeTrackerGUI();
            }
        });
    }

    static class FlatButton extends JButton {
        private Color normalBg;
        private Color hoverBg;

        public FlatButton(String text, Color normalBg, Color hoverBg) {
            super(text);
            this.normalBg = normalBg;
            this.hoverBg = hoverBg;
            
            setFont(new Font("Segoe UI", Font.BOLD, 14));
            setForeground(Color.WHITE);
            setFocusPainted(false);
            setContentAreaFilled(false);
            setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
            setOpaque(false);
            setBackground(normalBg);
            
            addMouseListener(new java.awt.event.MouseAdapter() {
                @Override
                public void mouseEntered(java.awt.event.MouseEvent e) {
                    setBackground(hoverBg);
                    repaint();
                }
                @Override
                public void mouseExited(java.awt.event.MouseEvent e) {
                    setBackground(normalBg);
                    repaint();
                }
            });
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            
            if (getModel().isPressed()) {
                g2.setColor(hoverBg.darker());
            } else if (getModel().isRollover()) {
                g2.setColor(hoverBg);
            } else {
                g2.setColor(getBackground());
            }
            
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
            g2.dispose();
            
            super.paintComponent(g);
        }
    }
}