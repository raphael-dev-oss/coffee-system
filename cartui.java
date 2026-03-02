import java.awt.*;
import java.io.FileWriter;
import javax.swing.*;

public class cartui extends JFrame {

    public cartui() {
        setTitle("Cart");
        setSize(400, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel box = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(150, 75, 0, 180));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
            }
        };
        box.setOpaque(false);
        box.setLayout(new BorderLayout(10, 10));
        box.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        add(box, BorderLayout.CENTER);

        JPanel listPanel = new JPanel();
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));
        JScrollPane scroll = new JScrollPane(listPanel);
        scroll.setBorder(null);
        scroll.setOpaque(false);
        scroll.getViewport().setOpaque(false);
        box.add(scroll, BorderLayout.CENTER);

        for (orderite item : cartdata.cart) {
            JPanel itemPanel = new JPanel(new GridLayout(3, 1));
            itemPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
            itemPanel.setBackground(new Color(255, 255, 255, 100));
            itemPanel.add(new JLabel("Coffee: " + item.coffeeName));
            itemPanel.add(new JLabel("Size: " + item.size));
            itemPanel.add(new JLabel("Price: $" + item.price));
            listPanel.add(itemPanel);
            listPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        }

        JPanel btnPanel = new JPanel();
        btnPanel.setOpaque(false);
        btnPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 10));
        box.add(btnPanel, BorderLayout.SOUTH);
        
        RoundedButton back = new RoundedButton("Back", 15);
        RoundedButton buy = new RoundedButton("Buy", 15);
        RoundedButton cancel = new RoundedButton("Cancel Order", 15);
        btnPanel.add(back);
        btnPanel.add(buy);
        btnPanel.add(cancel);

        back.addActionListener(e -> {
            dispose();
        });

        buy.addActionListener(e -> {
    try (FileWriter fw = new FileWriter("orders.txt", true)) {
        for (orderite item: cartdata.cart) {
            datastorage.orders.add(
                new orderui(
                    custumerdata.currenCustumer,
                    item.coffeeName,
                    item.size,
                    item.price
                )
            );
            String line =
                    item.coffeeName + "," +
                    item.size + "," +
                    item.price + "," +
                    custumerdata.currenCustumer + "," +
                    "Pending";
            fw.write(line + "\n");
        }
    } catch (Exception ex) {
        ex.printStackTrace();
    }
    JOptionPane.showMessageDialog(this, "Order Saved Successfully");
    cartdata.cart.clear();
});

        cancel.addActionListener(e -> {
            cartdata.cart.clear();
            dispose();
        });
        setVisible(true);
    }
}