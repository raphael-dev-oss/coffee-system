import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;

public class stock extends JFrame {

    DefaultTableModel model;
    JTable table;

    public stock() {

        setTitle("Coffee Shop - Stock");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setContentPane(new BackgroundPanel());
        setLayout(null);

        JPanel box = new JPanel() {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(150, 75, 0, 180));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
            }
        };

        box.setBounds(400, 150, 700, 500);
        box.setOpaque(false);
        box.setLayout(null);
        add(box);

        JLabel title = new JLabel("Stock Management");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setBounds(200, 20, 400, 40);
        title.setHorizontalAlignment(SwingConstants.CENTER);
        box.add(title);

        String[] col = {"Coffee", "Stock"};
        model = new DefaultTableModel(col, 0);
        table = new JTable(model);
        table.setRowHeight(30);

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBounds(50, 80, 600, 280);
        box.add(scroll);

        loadStock();


        RoundButton back = new RoundButton("Back", 30, new Color(139, 108, 92), new Color(169, 124, 100));

        RoundButton restock = new RoundButton(
                "Restock (+10)", 
                30,
                new Color(139,108,92),
                new Color(169,124,100)
        );

        back.setBounds(100, 380, 200, 60);
        restock.setBounds(400,380, 200, 60);
        box.add(back);
        box.add(restock);

        back.addActionListener(e -> {
            new dashboard(1);
            dispose();
        });

        restock.addActionListener(e -> restockCoffee());

        setVisible(true);
    }

    private void loadStock() {
        model.setRowCount(0);

        try (BufferedReader br = new BufferedReader(new FileReader("stock.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                model.addRow(line.split(","));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void restockCoffee() {

        int row = table.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select coffee");
            return;
        }

        int current = Integer.parseInt(model.getValueAt(row, 1).toString());
        current += 10;

        model.setValueAt(current, row, 1);

        saveStock();
    }

    private void saveStock() {

        try (FileWriter fw = new FileWriter("stock.txt")) {

            for (int i = 0; i < model.getRowCount(); i++) {
                fw.write(
                        model.getValueAt(i, 0) + "," +
                        model.getValueAt(i, 1) + "\n"
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
