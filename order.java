import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class order extends JFrame {

    public order() {
        setTitle("Coffee Shop System - Order");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        BackgroundPanel bg = new BackgroundPanel();
        bg.setLayout(null);
        setContentPane(bg);

        JPanel topBar = new JPanel();
        topBar.setBackground(Color.decode("#3d251e"));
        topBar.setBounds(0, 0, 1370, 60);
        bg.add(topBar);

        JLabel title = new JLabel("Select Coffee");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setBounds(0, 20, 800, 30);
        title.setHorizontalAlignment(SwingConstants.CENTER);
        topBar.add(title);

        JPanel sideBar = new JPanel();
        sideBar.setBackground(Color.decode("#8b6c5c"));
        sideBar.setBounds(0, 60, 180, 800);
        sideBar.setLayout(null);
        bg.add(sideBar);

        JButton orderBtn = new JButton("Home");
        JButton saleBtn = new JButton("Cart");
        JButton logBtn = new JButton("Logout");
        orderBtn.setBackground(Color.decode("#d8cbc4"));
        orderBtn.setForeground(Color.WHITE);
        orderBtn.setBounds(20, 50, 160, 60);
        saleBtn.setBounds(20, 130, 160, 60);
        saleBtn.setBackground(Color.decode("#d9cbc4"));
        saleBtn.setForeground(Color.WHITE);
        logBtn.setBounds(20, 600, 160, 60);
        logBtn.setBackground(Color.decode("#d8cbc4"));
        logBtn.setForeground(Color.WHITE);
        logBtn.setBorder(null);
        logBtn.setFocusPainted(false);
        logBtn.setContentAreaFilled(false);
        orderBtn.setBorder(null);
        orderBtn.setFocusPainted(false);
        saleBtn.setBorder(null);
        saleBtn.setFocusPainted(false);
        saleBtn.setContentAreaFilled(false);
        orderBtn.setContentAreaFilled(false);
        sideBar.add(orderBtn);
        sideBar.add(saleBtn);
        sideBar.add(logBtn);

        orderBtn.addActionListener(e -> { new order(); dispose(); });
        saleBtn.addActionListener(e -> { new cartui(); });
        logBtn.addActionListener(e -> { new MainMenu(); dispose(); });

        JPanel box = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(150, 75, 0, 180));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
            }
        };
        box.setBounds(300, 120, 900, 600);
        box.setOpaque(false);
        box.setLayout(null);
        bg.add(box);

        JPanel coffeePanel = new JPanel();
        coffeePanel.setBounds(40, 40, 820, 500);
        coffeePanel.setOpaque(false);
        coffeePanel.setLayout(new GridLayout(0, 3, 20, 20));
        box.add(coffeePanel);

        String[] coffeeName = {"Espresso","Latte","Americano","Caramel Latte","Macchiato"};
        String[] coffeeImage = {"espre.jpg","late.jpg","ame.jpg","caramel.jpg","macchiato.jpg"};

        for (int i = 0; i < coffeeName.length; i++) {
            int index = i;
            int coffeeStock = stock(coffeeName[index]);

            RoundButton coffeeBtn = new RoundButton(coffeeName[index], 25,
                    Color.decode("#8b6c5c"), Color.decode("#a97c64"));

            ImageIcon icon = new ImageIcon(coffeeImage[index]);
            Image img = icon.getImage().getScaledInstance(200, 112, Image.SCALE_SMOOTH);
            coffeeBtn.setIcon(new ImageIcon(img));
            coffeeBtn.setHorizontalTextPosition(SwingConstants.CENTER);
            coffeeBtn.setVerticalTextPosition(SwingConstants.BOTTOM);

            coffeeBtn.setText(coffeeName[index] + " (" + coffeeStock + ")");

            if (coffeeStock <= 0) {
                coffeeBtn.setEnabled(false);
                coffeeBtn.setText(coffeeName[index] + " (0)");
            }

            coffeeBtn.addMouseListener(new MouseAdapter() {
                public void mouseEntered(MouseEvent e) { coffeeBtn.setBackground(Color.decode("#a97c64")); }
                public void mouseExited(MouseEvent e) { coffeeBtn.setBackground(Color.decode("#8b6c5c")); }
            });

            coffeeBtn.addActionListener(e -> {
                if (coffeeStock > 0) {
                    new Size(coffeeName[index]);
                    updateStock(coffeeName[index], coffeeStock - 1);
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "No stock left for " + coffeeName[index]);
                }
            });

            coffeePanel.add(coffeeBtn);
        }

        setVisible(true);
    }

    private int stock(String coffeeName) {
        try (BufferedReader br = new BufferedReader(new FileReader("stock.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data[0].equals(coffeeName)) {
                    return Integer.parseInt(data[1]);
                }
            }
        } catch (Exception e) { e.printStackTrace(); }
        return 0;
    }

    private void updateStock(String coffeeName, int newStock) {
        try {
            File file = new File("stock.txt");
            List<String> lines = new ArrayList<>();
            try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                String line;
                while ((line = br.readLine()) != null) {
                    String[] data = line.split(",");
                    if (data[0].equals(coffeeName)) {
                        lines.add(coffeeName + "," + newStock);
                    } else {
                        lines.add(line);
                    }
                }
            }

            try (PrintWriter pw = new PrintWriter(file)) {
                for (String l : lines) pw.println(l);
            }

        } catch (Exception e) { e.printStackTrace(); }
    }

    public static void main(String[] args) {
        new order();
    }
}
