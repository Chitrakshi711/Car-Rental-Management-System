import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class CarRentalSystem extends JFrame {
    DefaultTableModel model;
    JTable table;
    JTextField customer = new JTextField(12), days = new JTextField(5);

    CarRentalSystem() {
        setTitle("Car Rental System");
        setSize(650, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        model = new DefaultTableModel(new String[]{"ID", "Car", "Rate / Day", "Status", "Customer"}, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        model.addRow(new Object[]{1, "Swift", 1500, "Available", "-"});
        model.addRow(new Object[]{2, "Baleno", 1800, "Available", "-"});
        model.addRow(new Object[]{3, "Creta", 2500, "Available", "-"});
        model.addRow(new Object[]{4, "Thar", 3000, "Available", "-"});
        model.addRow(new Object[]{5, "City", 2200, "Available", "-"});
        table = new JTable(model);

        JPanel form = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        form.add(new JLabel("Customer:")); form.add(customer);
        form.add(new JLabel("Days:")); form.add(days);

        JButton rent = new JButton("Rent Car");
        JButton back = new JButton("Return Car");
        JButton clear = new JButton("Clear");
        rent.addActionListener(e -> rentCar());
        back.addActionListener(e -> returnCar());
        clear.addActionListener(e -> { customer.setText(""); days.setText(""); table.clearSelection(); });

        JPanel buttons = new JPanel();
        buttons.add(rent); buttons.add(back); buttons.add(clear);

        add(new JLabel("                 CAR RENTAL MANAGEMENT", SwingConstants.CENTER), BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        JPanel bottom = new JPanel(new BorderLayout());
        bottom.add(form, BorderLayout.NORTH); bottom.add(buttons, BorderLayout.SOUTH);
        add(bottom, BorderLayout.SOUTH);
    }

    void rentCar() {
        int r = table.getSelectedRow();
        String name = customer.getText().trim();
        try {
            int d = Integer.parseInt(days.getText().trim());
            if (r < 0 || name.isEmpty() || d <= 0) throw new Exception();
            if (!model.getValueAt(r, 3).equals("Available")) {
                JOptionPane.showMessageDialog(this, "This car is already rented."); return;
            }
            int rate = (int) model.getValueAt(r, 2);
            int total = rate * d;
            model.setValueAt("Rented", r, 3);
            model.setValueAt(name, r, 4);
            JOptionPane.showMessageDialog(this, "Car rented successfully!\nTotal amount: Rs. " + total);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Select an available car and enter customer name and valid days.");
        }
    }

    void returnCar() {
        int r = table.getSelectedRow();
        if (r < 0) { JOptionPane.showMessageDialog(this, "Please select a car."); return; }
        if (!model.getValueAt(r, 3).equals("Rented")) {
            JOptionPane.showMessageDialog(this, "This car is not rented."); return;
        }
        model.setValueAt("Available", r, 3);
        model.setValueAt("-", r, 4);
        JOptionPane.showMessageDialog(this, "Car returned successfully!");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CarRentalSystem().setVisible(true));
    }
}
