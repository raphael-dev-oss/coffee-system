import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class Size extends JFrame {
    public Size(String coffeeName) {
        setTitle("Select Size");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setUndecorated(false);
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
        
        JLabel title = new JLabel("Select Size");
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

        JPanel centerPanel = new JPanel();
        centerPanel.setBounds(90, 30, 640, 440);
        centerPanel.setOpaque(false);
        centerPanel.setLayout(null);
        centerPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        box.add(centerPanel);

        JLabel coffeeLabel = new JLabel("Coffee: " + coffeeName);
        coffeeLabel.setHorizontalAlignment(SwingConstants.CENTER);
        coffeeLabel.setFont(new Font("Arial Black", Font.BOLD, 20));
        coffeeLabel.setForeground(Color.WHITE);
        coffeeLabel.setBounds(575, 100, 300, 40);
        add(coffeeLabel);

        RoundedButton smallBtn = new RoundedButton("Small - $2.5", 15);
        smallBtn.setBounds(100, 50, 300, 60);
        smallBtn.setLayout(null);
        RoundedButton mediumBtn = new RoundedButton("Medium - $3.5", 15);
        mediumBtn.setBounds(100, 130, 300, 60);
        mediumBtn.setLayout(null);
        RoundedButton largeBtn = new RoundedButton("Large - $4.5", 15);
        largeBtn.setBounds(100, 210, 300, 60);
        largeBtn.setLayout(null);

        RoundedButton[] sizeBtns = {smallBtn, mediumBtn, largeBtn};
        double[] prices = {2.5, 3.5, 4.5};
        String[] sizes = {"Small", "Medium", "Large"};

        for (int i = 0; i < sizeBtns.length; i++) {
            RoundedButton btn = sizeBtns[i];
            int idx = i;
            btn.setBackground(Color.decode("#8b6c5c"));
            btn.setForeground(Color.WHITE);
            centerPanel.add(btn);

            btn.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    btn.setBackground(Color.decode("#a97c64"));
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    btn.setBackground(Color.decode("#8b6c5c"));
                }
            });

            btn.addActionListener(e -> {
                new Cart(coffeeName, sizes[idx], prices[idx]);
                dispose();
            });
        }

        RoundedButton backBtn = new RoundedButton("Back", 15);
        backBtn.setBackground(Color.decode("#8b6c5c"));
        backBtn.setForeground(Color.WHITE);
        backBtn.setBounds(400, 400, 200, 50);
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

        backBtn.addActionListener(e -> {
            new order();
            dispose();
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new Size("Coffee1");
    }
}
