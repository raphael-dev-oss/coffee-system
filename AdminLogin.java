import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

class BackgroundPanel extends JPanel {
    Image bg = new ImageIcon("Background.jpg").getImage();

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(bg, 0, 0, getWidth(), getHeight(), this);
    }
}

class HamburgeButton extends JButton {
    public HamburgeButton() {
        super();
        setFocusPainted(false);
        setContentAreaFilled(false);
        setBorder(null);
        setPreferredSize(new Dimension(50, 50));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(Color.decode("#3d251e"));
        int width = getWidth();
        int height = getHeight();
        int lineHeight = 4;
        int gap = 6;
        int startY = (height - 3*lineHeight - 2*gap)/2;

        for (int i = 0; i < 3; i++) {
            g2.fillRect(10, startY + i*(lineHeight + gap), width - 20, lineHeight);
        }

        g2.dispose();
    }
}

class FrosteButton extends JButton {
    private int radius;

    public FrosteButton(String text, int radius) {
        super(text);
        this.radius = radius;
        setFocusPainted(false);
        setContentAreaFilled(false);
        setBorder(null);
        setForeground(Color.WHITE);
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(new Color(255, 255, 255, 80));
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), radius, radius);
        g2.dispose();
        super.paintComponent(g);
    }

    @Override
    protected void paintBorder(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setColor(new Color(255, 255, 255, 120));
        g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, radius, radius);
        g2.dispose();
    }
}

class RoundedButton extends JButton {
    private int radius;
    private Color bgColor;

    public RoundedButton(String text, int radius) {
        super(text);
        this.radius = radius;
        setFocusPainted(false);
        setBorderPainted(false);
        setContentAreaFilled(false);
        setOpaque(false);
        setForeground(Color.WHITE);
        bgColor = new Color(139, 108, 92);
    }

    @Override
    public void setBackground(Color c) {
        bgColor = c;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                            RenderingHints.VALUE_ANTIALIAS_ON);

        
        g2.setColor(bgColor);
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), radius, radius);

        g2.dispose();
        super.paintComponent(g);
    }

    @Override
    protected void paintBorder(Graphics g) {}
}


public class AdminLogin extends JFrame {

    private JPasswordField txtField;

    public AdminLogin() {
        setTitle("Admin Log In");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setContentPane(new BackgroundPanel());
        setLayout(null);

         JPanel loginPanel = new JPanel() {
        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D)g;
            
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(new Color(150, 75, 0, 180));
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
          }
       };
    
        loginPanel.setBackground(Color.decode("#3d251e"));
        loginPanel.setBounds(600, 200, 200, 300);
        loginPanel.setOpaque(false);
        loginPanel.setLayout(null);
        add(loginPanel);
        
        JLabel desLabel = new JLabel("<html><center>This is for admin only,if you're not admin, click back</html></center>");
        desLabel.setBounds(20, 200, 160, 50);
        desLabel.setForeground(Color.WHITE);
        desLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        desLabel.setHorizontalAlignment(SwingConstants.CENTER);
        desLabel.setLayout(null);
        loginPanel.add(desLabel);
        
        txtField = new JPasswordField();
        txtField.setBounds(25, 30, 150, 30);
        txtField.setFont(new Font("Arial", Font.PLAIN, 16));
        txtField.setLayout(null);
        loginPanel.add(txtField);

        RoundedButton backBtn = new RoundedButton("Back", 15);
        backBtn.setBounds(25, 130, 150, 40);
        backBtn.setBackground(Color.decode("#8b6c5c"));
        backBtn.setForeground(Color.WHITE);
        backBtn.setLayout(null);
        loginPanel.add(backBtn);
        
        backBtn.addMouseListener(new MouseAdapter() {
         @Override
         public void mouseEntered(MouseEvent e) {
            backBtn.setBackground(Color.decode("#a97c64"));
        }

         @Override
         public void mouseExited(MouseEvent e) {
            backBtn.setBackground(Color.decode("#8b6c5c"));
        }
       });
        
        
        RoundedButton adminBtn = new RoundedButton("LOGIN", 15);
        adminBtn.setBounds(25, 80, 150, 40);
        adminBtn.setBackground(Color.decode("#3d251e"));
        adminBtn.setForeground(Color.WHITE);
        adminBtn.setLayout(null);
        loginPanel.add(adminBtn);
        
       adminBtn.addMouseListener(new MouseAdapter() {
         @Override
         public void mouseEntered(MouseEvent e) {
            adminBtn.setBackground(Color.decode("#a97c64"));
        }

         @Override
         public void mouseExited(MouseEvent e) {
            adminBtn.setBackground(Color.decode("#8b6c5c"));
        }
       });
        
        backBtn.addActionListener(e -> {
            loginPanel.setVisible(false);
            new MainMenu();
            this.dispose();
        });


         adminBtn.addActionListener(e -> {
           String password = new String(txtField.getPassword());

           if(password.equals("1234")) {
              JOptionPane.showMessageDialog(this, "Welcome Admin");
              new dashboard(1);
              this.dispose();
         } else {
              JOptionPane.showMessageDialog(this, "Wrong PIN. Enter members only!");
         }
      });


        setVisible(true);
    }

    public static void main(String[] args) {
        new MainMenu();
    }
}
