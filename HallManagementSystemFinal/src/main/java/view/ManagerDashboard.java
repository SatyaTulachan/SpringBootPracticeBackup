package view;

import controller.BookingController;
import controller.IssueController;
import model.*;
import util.FileUtil;
import util.FilePaths;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ManagerDashboard extends JFrame {

    private User user;
    private BookingController bookingController = new BookingController();
    private IssueController issueController     = new IssueController();

    public ManagerDashboard(User user) {
        this.user = user;
        setTitle(user.getDashboardTitle());
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(3, 1, 10, 10));
        setLocationRelativeTo(null);

        JButton viewSalesBtn      = new JButton("View Sales Reports");
        JButton customerIssuesBtn = new JButton("Customer Issues");
        JButton logoutBtn         = new JButton("Logout");

        viewSalesBtn.addActionListener(e -> {
            JFrame salesFrame = new JFrame("Sales Dashboard");
            salesFrame.setSize(800, 400);
            salesFrame.setLocationRelativeTo(null);
            salesFrame.setLayout(new BorderLayout());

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

            filterBtn.addActionListener(ev ->
                    loadSales(model, totalLabel, (String) filterCombo.getSelectedItem()));

            JButton closeBtn = new JButton("Close");
            closeBtn.addActionListener(ev -> salesFrame.dispose());

            JPanel bottomPanel = new JPanel(new BorderLayout());
            JPanel closePnl = new JPanel();
            closePnl.add(closeBtn);
            bottomPanel.add(totalLabel, BorderLayout.WEST);
            bottomPanel.add(closePnl, BorderLayout.EAST);

            salesFrame.add(filterPanel, BorderLayout.NORTH);
            salesFrame.add(new JScrollPane(table), BorderLayout.CENTER);
            salesFrame.add(bottomPanel, BorderLayout.SOUTH);
            salesFrame.setVisible(true);
        });

        customerIssuesBtn.addActionListener(e -> {
            JFrame issueFrame = new JFrame("Customer Issues");
            issueFrame.setSize(750, 400);
            issueFrame.setLocationRelativeTo(null);
            issueFrame.setLayout(new BorderLayout());

            String[] columns = {"Issue ID", "Customer", "Hall", "Description", "Status", "Assigned To"};
            DefaultTableModel model = new DefaultTableModel(columns, 0) {
                public boolean isCellEditable(int r, int c) { return false; }
            };

            JTable table = new JTable(model);
            loadIssues(model);

            JPanel btnPanel   = new JPanel();
            JButton assignBtn = new JButton("Assign Scheduler");
            JButton statusBtn = new JButton("Change Status");
            JButton closeBtn  = new JButton("Close");

            assignBtn.addActionListener(ev -> {
                int selectedRow = table.getSelectedRow();
                if (selectedRow == -1) {
                    JOptionPane.showMessageDialog(issueFrame, "Please select an issue.");
                    return;
                }

                String issueId = (String) model.getValueAt(selectedRow, 0);

                List<String> schedulerIds   = new ArrayList<>();
                List<String> schedulerNames = new ArrayList<>();
                for (String line : FileUtil.readLines(FilePaths.USERS)) {
                    String[] parts = line.split(",");
                    if (parts.length >= 4 && parts[3].trim().equals("Scheduler")) {
                        schedulerIds.add(parts[0].trim());
                        schedulerNames.add(parts[1].trim());
                    }
                }

                if (schedulerNames.isEmpty()) {
                    JOptionPane.showMessageDialog(issueFrame, "No schedulers available.");
                    return;
                }

                JComboBox<String> schedulerCombo =
                        new JComboBox<>(schedulerNames.toArray(new String[0]));

                int result = JOptionPane.showConfirmDialog(issueFrame,
                        new Object[]{"Assign to scheduler:", schedulerCombo},
                        "Assign Scheduler", JOptionPane.OK_CANCEL_OPTION);

                if (result == JOptionPane.OK_OPTION) {
                    String schedulerId = schedulerIds.get(schedulerCombo.getSelectedIndex());
                    for (Issue issue : issueController.getAllIssues()) {
                        if (issue.getIssueId().equals(issueId)) {
                            issue.setAssignedSchedulerId(schedulerId);
                            issueController.updateIssue(issue);
                            break;
                        }
                    }
                    loadIssues(model);
                    JOptionPane.showMessageDialog(issueFrame, "Scheduler assigned.");
                }
            });

            statusBtn.addActionListener(ev -> {
                int selectedRow = table.getSelectedRow();
                if (selectedRow == -1) {
                    JOptionPane.showMessageDialog(issueFrame, "Please select an issue.");
                    return;
                }

                String issueId = (String) model.getValueAt(selectedRow, 0);
                String[] statuses = {"In Progress", "Done", "Closed", "Cancelled"};
                JComboBox<String> statusCombo = new JComboBox<>(statuses);

                int result = JOptionPane.showConfirmDialog(issueFrame,
                        new Object[]{"Select new status:", statusCombo},
                        "Change Status", JOptionPane.OK_CANCEL_OPTION);

                if (result == JOptionPane.OK_OPTION) {
                    for (Issue issue : issueController.getAllIssues()) {
                        if (issue.getIssueId().equals(issueId)) {
                            issue.setStatus((String) statusCombo.getSelectedItem());
                            issueController.updateIssue(issue);
                            break;
                        }
                    }
                    loadIssues(model);
                    JOptionPane.showMessageDialog(issueFrame, "Status updated.");
                }
            });

            closeBtn.addActionListener(ev -> issueFrame.dispose());
            btnPanel.add(assignBtn);
            btnPanel.add(statusBtn);
            btnPanel.add(closeBtn);

            issueFrame.add(new JScrollPane(table), BorderLayout.CENTER);
            issueFrame.add(btnPanel, BorderLayout.SOUTH);
            issueFrame.setVisible(true);
        });

        logoutBtn.addActionListener(e -> { new MainMenu(); dispose(); });

        add(viewSalesBtn);
        add(customerIssuesBtn);
        add(logoutBtn);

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

    private void loadIssues(DefaultTableModel model) {
        model.setRowCount(0);
        for (Issue issue : issueController.getAllIssues()) {
            model.addRow(new Object[]{
                    issue.getIssueId(), issue.getCustomerName(), issue.getHallName(),
                    issue.getDescription(), issue.getStatus(), issue.getAssignedSchedulerId()
            });
        }
    }
}