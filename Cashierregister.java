import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.FileWriter;
import java.io.IOException;

public class Cashierregister extends JFrame {

    JTextField usernameField;
    JPasswordField passwordField;

    public Cashierregister() {

        setTitle("Register Cashier");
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
        loginPanel.setBounds(430, 200, 500, 500);
        loginPanel.setOpaque(false);
        loginPanel.setLayout(null);
        add(loginPanel);

        JLabel title = new JLabel("Register New Cashier");
        title.setBounds(0,120,1370,50);
        title.setHorizontalAlignment(SwingConstants.CENTER);
        title.setFont(new Font("Arial Black",Font.BOLD,40));
        title.setForeground(Color.WHITE);
        add(title);

        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(25, 40, 200, 30);
        userLabel.setFont(new Font("Arial",Font.BOLD,20));
        userLabel.setLayout(null);
        userLabel.setForeground(Color.WHITE);
        loginPanel.add(userLabel);

        usernameField = new JTextField();
        usernameField.setBounds(25, 90, 400, 40);
        usernameField.setLayout(null);
        loginPanel.add(usernameField);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(25, 150, 200, 30);
        passLabel.setFont(new Font("Arial",Font.BOLD,20));
        passLabel.setLayout(null);
        passLabel.setForeground(Color.WHITE);
        loginPanel.add(passLabel);

        passwordField = new JPasswordField();
        passwordField.setBounds(25, 200, 400, 40);
        passwordField.setLayout(null);
        loginPanel.add(passwordField);

        RoundButton back = new RoundButton("Back", 10, new Color(139,108, 92), new Color(169, 124, 100));
        back.setLayout(null);
        back.setBounds(20, 350, 100, 25);
        loginPanel.add(back);

        RoundButton registerBtn = new RoundButton(
                "Create Account",
                25,
                new Color(139,108,92),
                new Color(169,124,100)
        );
        registerBtn.setBounds(150, 320, 200, 50);
        registerBtn.setLayout(null);
        loginPanel.add(registerBtn);

        registerBtn.addMouseListener(new MouseAdapter(){
            public void mouseEntered(MouseEvent e){
                registerBtn.setBackground(registerBtn.hoverColor);
            }
            public void mouseExited(MouseEvent e){
                registerBtn.setBackground(registerBtn.normalColor);
            }
        });

        registerBtn.addActionListener(e -> {
            String username = usernameField.getText();
            String password = new String(passwordField.getPassword());

            try {
                FileWriter write = new FileWriter("cashier.txt", true);
                write.write(username + "," + password + "\n");
                write.close();

                JOptionPane.showMessageDialog(this, "Account Saved");
            } catch (IOException ex) {
                ex.printStackTrace();
            }
            new CashierLog();
            dispose();
        });
        back.addActionListener(e -> {
            new MainMenu();
            dispose();
        });

        setVisible(true);
    }

    private void register() {

        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());

        if(username.isEmpty() || password.isEmpty()){
            JOptionPane.showMessageDialog(this,"Please fill all fields!");
            return;
        }

        datastorage.cashiers.add(new Cashier(username,password));

        JOptionPane.showMessageDialog(this,"Account Created Successfully!");
        new CashierLog();
        dispose();
    }
}