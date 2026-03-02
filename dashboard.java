import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class dashboard extends JFrame {

    int adminNum;

    public dashboard(int adminNum) {
        this.adminNum = adminNum;

        setTitle("Coffee Shop System");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setContentPane(new BackgroundPanel());
        setLayout(null);

        JPanel box = new JPanel() {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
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

        JLabel title = new JLabel("Dashboard");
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

        JButton orderBtn = new JButton("About");
        JButton saleBtn = new JButton("Report");
        JButton logBtn = new JButton("Logout");
        JButton conBtn = new JButton("Stock");
        conBtn.setBackground(Color.decode("#d8cbc4"));
        conBtn.setForeground(Color.WHITE);
        conBtn.setBorder(null);
        conBtn.setFocusPainted(false);
        conBtn.setContentAreaFilled(false);
        conBtn.setBounds(20, 200, 160, 60);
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
        sideBar.add(conBtn);

        orderBtn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { orderBtn.setBackground(Color.decode("#a97c64")); }
            public void mouseExited(MouseEvent e) { orderBtn.setBackground(Color.decode("#d8cbc4")); }
        });

        saleBtn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { saleBtn.setBackground(Color.decode("#a97c64")); }
            public void mouseExited(MouseEvent e) { saleBtn.setBackground(Color.decode("#d9cbc4")); }
        });

        conBtn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { conBtn.setBackground(Color.decode("#a97c64")); }
            public void mouseExited(MouseEvent e) { conBtn.setBackground(Color.decode("#d8cbc4")); }
        });

        RoundButton cashier = new RoundButton("Cashier Sale", 30, new Color(139,108,92), new Color(169,124,100));
        cashier.setBounds(390, 200, 250, 70);
        box.add(cashier);

        RoundButton con = new RoundButton("Control Order", 30, new Color(139,108,92), new Color(169,124,100));
        con.setBounds(70, 200, 250, 70);
        box.add(con);

        cashier.addActionListener(e -> {
            new CashierSales();
            dispose();
        });

        con.addActionListener(e -> {
            new OrderControl();
            dispose();
        });

        conBtn.addActionListener(e -> {
            new stock();
            dispose();
        });

        logBtn.addActionListener(e -> {
            new MainMenu();
            dispose();
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new MainMenu();
    }
}
