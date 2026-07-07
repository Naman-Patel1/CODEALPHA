import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class Theme {

    public static final Color BG_COLOR = new Color(241, 245, 249);       
    public static final Color CARD_BG = Color.WHITE;
    public static final Color PRIMARY = new Color(37, 99, 235);         
    public static final Color PRIMARY_HOVER = new Color(29, 78, 216);   
    public static final Color DANGER = new Color(225, 29, 72);          
    public static final Color DANGER_HOVER = new Color(190, 18, 60);    
    public static final Color TEXT_DARK = new Color(15, 23, 42);        
    public static final Color TEXT_MUTED = new Color(100, 116, 139);    
    public static final Color BORDER_COLOR = new Color(226, 232, 240);  

    public static final Font FONT_TITLE = new Font("Segoe UI", Font.BOLD, 22);
    public static final Font FONT_SUBTITLE = new Font("Segoe UI", Font.BOLD, 16);
    public static final Font FONT_BODY = new Font("Segoe UI", Font.PLAIN, 14);
    public static final Font FONT_BUTTON = new Font("Segoe UI", Font.BOLD, 14);

    public static void applyTheme() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            
        }
    }

    public static void styleFrame(JFrame frame) {
        frame.getContentPane().setBackground(BG_COLOR);
    }

    public static void stylePanel(JPanel panel) {
        panel.setBackground(BG_COLOR);
    }

    public static void styleCardPanel(JPanel panel) {
        panel.setBackground(CARD_BG);
        panel.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(BORDER_COLOR, 1, true),
            new EmptyBorder(20, 20, 20, 20)
        ));
    }

    public static void styleLabel(JLabel label) {
        label.setFont(FONT_BODY);
        label.setForeground(TEXT_DARK);
    }

    public static void styleTitleLabel(JLabel label) {
        label.setFont(FONT_TITLE);
        label.setForeground(PRIMARY);
    }

    public static void styleTextField(JTextField textField) {
        textField.setFont(FONT_BODY);
        textField.setBackground(CARD_BG);
        textField.setForeground(TEXT_DARK);
        textField.setCaretColor(PRIMARY);
        textField.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(BORDER_COLOR, 1, true),
            new EmptyBorder(8, 12, 8, 12)
        ));
    }

    public static class FlatButton extends JButton {
        private Color normalBg;
        private Color hoverBg;

        public FlatButton(String text, Color normalBg, Color hoverBg) {
            super(text);
            this.normalBg = normalBg;
            this.hoverBg = hoverBg;
            
            setFont(FONT_BUTTON);
            setForeground(Color.WHITE);
            setFocusPainted(false);
            setContentAreaFilled(false);
            setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
            setOpaque(false);
            setBackground(normalBg);
            
            addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    setBackground(hoverBg);
                    repaint();
                }
                @Override
                public void mouseExited(MouseEvent e) {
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
