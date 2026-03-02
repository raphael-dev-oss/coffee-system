import javax.swing.*;
import javax.swing.plaf.BorderUIResource;

import java.awt.BorderLayout;
import java.awt.Color;
import java.io.*;
import java.util.*;
import javax.swing.table.DefaultTableModel;

public class CashierSales extends JFrame{

    public CashierSales() {
        setTitle("Cashier Sales");
        setSize(600, 400);
        getContentPane().setBackground(new Color(230, 204, 178));
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);

        String[] cols = {"Cashier","Total Sales"};
        DefaultTableModel model = new DefaultTableModel(cols,0);
        JTable table = new JTable(model);

        JPanel panel = new JPanel();
        panel.setBackground(new Color(222, 184, 135));

        JButton botton = new JButton("Clear");
        panel.add(botton);
        add(panel,BorderLayout.EAST);

        botton.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
            return;
            }
            model.removeRow(row);
            saveOrders();

            JOptionPane.showMessageDialog(this, "Order Clear");
        });
        
        Map<String,Double> sales = new HashMap<>();
        try (BufferedReader br = new BufferedReader(new FileReader("orders.txt"))) {
            String line;

            while((line = br.readLine()) !=null) {
                String[] data = line.split(",");
                String cashier = data[3];
                double price = Double.parseDouble(data[2]);
                String status = data[4];

                if(status.equals("Done")) {
                    sales.put(cashier,sales.getOrDefault(cashier,0.0) + price);
                }
            }
        } catch(Exception e) {
            e.printStackTrace();
        }
        for(String c : sales.keySet()) {
            model.addRow(new Object[] {c, sales.get(c)});
        }
        add(new JScrollPane(table));
        setVisible(true);
    }

    private void saveOrders() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'saveOrders'");
    }
}
