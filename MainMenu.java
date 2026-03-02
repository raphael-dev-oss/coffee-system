import javax.swing.*;
import java.awt.*;

public class MainMenu extends JFrame {

    public MainMenu() {
        setTitle("Coffee Shop System");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setContentPane(new BackgroundPanel());
        setLayout(null);

        JLabel title = new JLabel("Coffee Shop", SwingConstants.CENTER);
        title.setBounds(0, 100, 1370, 60);
        title.setFont(new Font("Arial Black", Font.BOLD, 50));
        title.setForeground(Color.WHITE);
        add(title);

        RoundButton cashierBtn = new RoundButton("Cashier Login", 30, new Color(139,108,92), new Color(169,124,100));
        cashierBtn.setBounds(560, 300, 250, 70);
        add(cashierBtn);

        RoundButton adminBtn = new RoundButton("Admin Login", 30, new Color(139,108,92), new Color(169,124,100));
        adminBtn.setBounds(560, 400, 250, 70);
        add(adminBtn);

        cashierBtn.addActionListener(e -> {
            new CashierLog();
            dispose();
        });

        adminBtn.addActionListener(e -> {
            new AdminLogin();
            dispose();
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new MainMenu();
    }
}