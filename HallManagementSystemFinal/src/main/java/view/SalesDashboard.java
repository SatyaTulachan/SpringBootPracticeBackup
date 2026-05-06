package view;

import controller.BookingController;
import model.Booking;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;

public class SalesDashboard extends JFrame {

    private BookingController bookingController = new BookingController();

    public SalesDashboard() {
        setTitle("Sales Dashboard");
        setSize(800, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);

        JPanel filterPanel = new JPanel();
        String[] filters = {"All", "Weekly", "Monthly", "Yearly"};
        JComboBox<String> filterCombo = new JComboBox<>(filters);
        JButton filterBtn = new JButton("Filter");
        filterPanel.add(new JLabel("View:"));
        filterPanel.add(filterCombo);
        filterPanel.add(filterBtn);

        String[] columns = {"Booking ID", "Customer", "Hall", "Date", "Cost (RM)", "Status"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };

        JTable table = new JTable(model);
        JLabel totalLabel = new JLabel("Total Revenue: RM 0.00");
        totalLabel.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

        loadSales(model, totalLabel, "All");

        filterBtn.addActionListener(e ->
                loadSales(model, totalLabel, (String) filterCombo.getSelectedItem()));

        JButton closeBtn = new JButton("Close");
        closeBtn.addActionListener(e -> dispose());

        JPanel bottomPanel = new JPanel(new BorderLayout());
        JPanel closePnl = new JPanel();
        closePnl.add(closeBtn);
        bottomPanel.add(totalLabel, BorderLayout.WEST);
        bottomPanel.add(closePnl, BorderLayout.EAST);

        add(filterPanel, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    private void loadSales(DefaultTableModel model, JLabel totalLabel, String filter) {
        model.setRowCount(0);
        double total = 0;
        LocalDate now = LocalDate.now();

        for (Booking b : bookingController.getAllBookings()) {
            if (b.getStatus().equals("Cancelled")) continue;

            boolean include = false;
            try {
                LocalDate bookingDate = LocalDate.parse(b.getBookingDate());
                switch (filter) {
                    case "Weekly":  include = !bookingDate.isBefore(now.minusWeeks(1));  break;
                    case "Monthly": include = !bookingDate.isBefore(now.minusMonths(1)); break;
                    case "Yearly":  include = !bookingDate.isBefore(now.minusYears(1));  break;
                    default:        include = true;
                }
            } catch (Exception ex) {
                include = true;
            }

            if (include) {
                model.addRow(new Object[]{
                        b.getBookingId(), b.getCustomerName(), b.getHallName(),
                        b.getBookingDate(), b.getTotalCost(), b.getStatus()
                });
                total += b.getTotalCost();
            }
        }
        totalLabel.setText("Total Revenue: RM " + String.format("%.2f", total));
    }
}