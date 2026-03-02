import javax.swing.*;
import java.awt.*;
import java.io.*;
import javax.swing.table.DefaultTableModel;

public class OrderControl extends JFrame {
    DefaultTableModel model;
    JTable table;

    public OrderControl() {
        setTitle("Order Control");
        setSize(900, 600);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(230, 204, 178));
        setLayout(new BorderLayout());

        String[] columns = {"Cofee","Size","Price","Cashier","Status"};
        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);
        loadOrders();
        JScrollPane Scroll = new JScrollPane(table);
        add(Scroll,BorderLayout.CENTER);

        JPanel btnPanel = new JPanel();
        btnPanel.setBackground(new Color(222, 184, 135));

        JButton clear = new JButton("Clear");
        JButton preparing = new JButton("Preparing");
        JButton done = new JButton("Done");
        JButton cancel = new JButton("Cancel");
        btnPanel.add(clear);
        btnPanel.add(preparing);
        btnPanel.add(done);
        btnPanel.add(cancel);
        add(btnPanel,BorderLayout.SOUTH);

        preparing.addActionListener(e -> updateStatus("Preparing"));
        done.addActionListener(e -> updateStatus("Done"));
        cancel.addActionListener(e -> updateStatus("Cancel"));
        clear.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
            return;
            }
            model.removeRow(row);
            saveOrders();

            JOptionPane.showMessageDialog(this, "Order Clear");
        });

        setVisible(true);
    }

    private void updateStatus(String status) {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select order First");
            return;
        }

        model.setValueAt(status, row, 4);
        saveOrders();
        JOptionPane.showMessageDialog(this, "Order merked as" + status);
    }

    private void loadOrders() {
        model.setRowCount(0);

        try (BufferedReader br = new BufferedReader(new FileReader("orders.txt"))) {
            String line;
            while((line = br.readLine()) !=null) {
                model.addRow(line.split(","));
            }
        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    private void saveOrders() {
        try (FileWriter fw = new FileWriter("orders.txt")) {
            for(int i=0;i<model.getRowCount(); i++) {
                fw.write(
                    model.getValueAt(i, 0)+","+
                    model.getValueAt(i, 1)+","+
                    model.getValueAt(i, 2)+","+
                    model.getValueAt(i,3)+","+
                    model.getValueAt(i, 4)+"\n"
                );
            }
        } catch(Exception e) {
            e.printStackTrace();
        }
    }
    
}
