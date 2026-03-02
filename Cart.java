import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseAdapter;

class BackgrPanel extends JPanel {
    Image bg = new ImageIcon("Background.jpg").getImage();

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(bg, 0, 0, getWidth(), getHeight(), this);
    }
}


class FrosBtton extends JButton {
    private int radius;

    public FrosBtton(String text, int radius) {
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


public class Cart extends JFrame {
    public Cart(String coffeeName, String size, double price) {
        setTitle("Cart");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setContentPane(new BackgroundPanel());
        setLayout(null);

        JPanel box = new JPanel() {
        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D)g;
            
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(new Color(150, 75, 0, 180));
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
          }
       };
    
        box.setBackground(new Color(150, 75, 0, 180));
        box.setBounds(400, 150, 700, 500);
        box.setOpaque(false);
        box.setLayout(null);
        add(box);
        
        JPanel topBar = new JPanel();
        topBar.setBackground(Color.decode("#3d251e"));
        topBar.setBounds(0, 0, 1370, 60);
        add(topBar);
        
        JLabel title = new JLabel("Choose Coffee");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setBounds(0, 20, 800, 30);
        title.setHorizontalAlignment(SwingConstants.CENTER);
        topBar.add(title);
        
        JPanel sideBar = new JPanel();
        sideBar.setBackground(Color.decode("#8b6c5c"));
        sideBar.setBounds(0, 60, 180, 800);
        sideBar.setLayout(null);
        add(sideBar);
        
        JButton home = new JButton("Home");
        JButton cart = new JButton("Cart");
        JButton logout = new JButton("Logout");
        home.setBackground(Color.decode("#d8cbc4"));
        home.setForeground(Color.WHITE);
        home.setBounds(20, 50, 160, 60);
        cart.setBounds(20, 130, 160, 60);
        cart.setBackground(Color.decode("#d9cbc4"));
        cart.setForeground(Color.WHITE);
        logout.setBounds(20, 500, 160, 60);
        logout.setBackground(Color.decode("#d8cbc4"));
        logout.setForeground(Color.WHITE);
        logout.setBorder(null);
        logout.setFocusPainted(false);
        logout.setContentAreaFilled(false);
        home.setBorder(null);
        home.setFocusPainted(false);
        cart.setBorder(null);
        cart.setFocusPainted(false);
        cart.setContentAreaFilled(false);
        home.setContentAreaFilled(false);
        sideBar.add(home);
        sideBar.add(cart);
        sideBar.add(logout);

        home.addActionListener(e -> {
            new order();
            dispose();
        });

        cart.addActionListener(e -> {
            new cartui();
        });

        logout.addActionListener(e -> {
            new MainMenu();
            dispose();
        });

        JLabel coffee1 = new JLabel("Coffee: " + coffeeName);
        coffee1.setBounds(100, 120, 500, 200);
        coffee1.setHorizontalAlignment(SwingConstants.CENTER);
        coffee1.setForeground(Color.decode("#f6ffbc"));
        coffee1.setFont(new Font("Arial Black", Font.BOLD, 15));
        box.add(coffee1);

        JLabel size1 = new JLabel("Size: " + size);
        size1.setBounds(100, 90, 500, 200);
        size1.setHorizontalAlignment(SwingConstants.CENTER);
        size1.setForeground(Color.decode("#f6ffbc"));
        size1.setFont(new Font("Arial Black", Font.BOLD, 15));
        box.add(size1);

        JLabel price1 = new JLabel("Price: $"+ price);
        price1.setBounds(100, 130, 500, 250);
        price1.setHorizontalAlignment(SwingConstants.CENTER);
        price1.setForeground(Color.decode("#ff8c8c"));
        price1.setFont(new Font("Arial Black", Font.BOLD, 15));
        box.add(price1);

        RoundedButton backBtn = new RoundedButton("Back", 15);
        backBtn.setBounds(200, 300, 100, 50);
        backBtn.setBackground(Color.decode("#8b6c5c"));
        backBtn.setForeground(Color.WHITE);
        box.add(backBtn);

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
        RoundedButton addcart = new RoundedButton("Add To Cart", 15);
        addcart.setBounds(400, 300, 100, 50);
        addcart.setBackground(Color.decode("#8b6c5c"));
        addcart.setForeground(Color.WHITE);
        box.add(addcart);

        addcart.addMouseListener(new MouseAdapter() {
         @Override
         public void mouseEntered(MouseEvent e) {
            addcart.setBackground(Color.decode("#a97c64"));
        }

         @Override
         public void mouseExited(MouseEvent e) {
            
            addcart.setBackground(Color.decode("#8b6c5c"));
        }
       });
        
        backBtn.addActionListener(e -> {
            new Size(coffeeName);
            dispose();
        });
        
        addcart.addActionListener(e -> {
            cartdata.cart.add(new orderite(coffeeName, size, price));
            new order();
            dispose();
        });
        setVisible(true);
        
    }
}