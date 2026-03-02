import javax.swing.*;
import java.awt.*;
import java.io.BufferedReader;
import java.io.FileReader;

public class CashierLog extends JFrame {

    JTextField usernameField;
    JPasswordField passwordField;

    public CashierLog() {
        setTitle("Cashier Login");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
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
        loginPanel.setBounds(430, 200, 500, 500);
        loginPanel.setOpaque(false);
        loginPanel.setLayout(null);
        add(loginPanel);

        JLabel title = new JLabel("Cashier Login", SwingConstants.CENTER);
        title.setBounds(0, 120, 1370, 50);
        title.setFont(new Font("Arial Black", Font.BOLD, 40));
        title.setForeground(Color.WHITE);
        add(title);

        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(25, 40, 200, 30);
        userLabel.setFont(new Font("Arial", Font.BOLD, 20));
        userLabel.setForeground(Color.WHITE);
        userLabel.setLayout(null);
        loginPanel.add(userLabel);

        usernameField = new JTextField();
        usernameField.setBounds(25, 90, 400, 40);
        usernameField.setLayout(null);
        loginPanel.add(usernameField);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(25, 150, 200, 30);
        passLabel.setFont(new Font("Arial", Font.BOLD, 20));
        passLabel.setForeground(Color.WHITE);
        passLabel.setLayout(null);
        loginPanel.add(passLabel);

        passwordField = new JPasswordField();
        passwordField.setBounds(25, 200, 400, 40);
        passwordField.setLayout(null);
        loginPanel.add(passwordField);

        RoundButton back = new RoundButton("Back", 10, new Color(139,108, 92), new Color(169, 124, 100));
        back.setLayout(null);
        back.setBounds(20, 350, 100, 25);
        loginPanel.add(back);

        RoundButton loginBtn = new RoundButton("Login", 25, new Color(139,108,92), new Color(169,124,100));
        loginBtn.setBounds(150, 320, 200, 50);
        loginBtn.setLayout(null);
        loginPanel.add(loginBtn);

        loginBtn.addActionListener(e -> {
            String username = usernameField.getText();
            String password = new String(passwordField.getPassword());
            boolean found = false;

            try {
                BufferedReader reader = new BufferedReader(new FileReader("cashier.txt"));
                String line;
                while ((
                line = reader.readLine()) != null) {
                    String[] data = line.split(",");
                    if (data[0].equals(username) && data[1].equals(password)) {
                        found = true;
                        break;
                    }
                }
                reader.close();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
            if (found) {
                JOptionPane.showMessageDialog(this, "Login Seccessfull");
                new order();
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid Input");
            }
        });

        RoundButton registerBtn = new RoundButton("Register Account", 25, new Color(139,108,92), new Color(169,124,100));
        registerBtn.setBounds(125, 400, 250, 50);
        registerBtn.setLayout(null);
        loginPanel.add(registerBtn);

        registerBtn.addActionListener(e -> {
            new Cashierregister();
            dispose();
        });

        back.addActionListener(e -> {
            new MainMenu();
            dispose();
        });

        setVisible(true);
    }

    private void login() {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());

        for (Cashier c : datastorage.cashiers) {
            if (c.name.equals(username) && c.password.equals(password)) {
                JOptionPane.showMessageDialog(this, "Login Successful");
                new order();
                dispose();
                return;
            }
        }

        JOptionPane.showMessageDialog(this, "Invalid Username or Password");
    }
}