import javax.swing.*;
import java.awt.*;

public class cutumerlogin extends JFrame {
    
    public cutumerlogin() {
        setTitle("Customer Info");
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
        loginPanel.setBounds(500, 200, 400, 300);
        loginPanel.setOpaque(false);
        loginPanel.setLayout(null);
        add(loginPanel);

        JLabel name = new JLabel("Name:");
        JTextField nameF = new JTextField();

        JLabel address = new JLabel("Address:");
        JTextField addressF = new JTextField();

        JLabel number = new JLabel("NUmber:");
        JTextField numberF = new JTextField();

        JButton continueB = new JButton("Continue");

        name.setBounds(50, 50, 100, 30);
        nameF.setBounds(150, 50, 180, 30);
        address.setBounds(50, 100, 100, 30);
        addressF.setBounds(150, 100, 180, 30);
        number.setBounds(50, 150, 100, 30);
        numberF.setBounds(150, 150, 180,30);
        continueB.setBounds(120, 220, 150, 40);
        continueB.setBackground(Color.decode("#a97c64"));
        loginPanel.add(name);
        loginPanel.add(nameF);
        loginPanel.add(address);
        loginPanel.add(addressF);
        loginPanel.add(number);
        loginPanel.add(numberF);
        loginPanel.add(continueB);

        continueB.addActionListener(e -> {
            if(nameF.getText().isEmpty() ||
        addressF.getText().isBlank() ||
    numberF.getText().isEmpty()) {
        JOptionPane.showMessageDialog(this,"Fill the login");
        return;
    }
    custumerlogged.currenCustumer = new custumer (
        nameF.getText(),
        addressF.getText(),
        numberF.getText());
        new order();
        dispose();
        });
        setVisible(true);
    }
}
