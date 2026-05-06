package view;

import controller.BookingController;
import controller.LoginController;
import model.*;
import util.FileUtil;
import util.FilePaths;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class AdminPanel extends JFrame {

    private User user;
    private BookingController bookingController = new BookingController();

    public AdminPanel(User user) {
        this.user = user;
        setTitle(user.getDashboardTitle());
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(4, 1, 10, 10));
        setLocationRelativeTo(null);

        JButton manageStaffBtn    = new JButton("Manage Scheduler Staff");
        JButton manageUsersBtn    = new JButton("Manage Users");
        JButton manageBookingsBtn = new JButton("Manage Bookings");
        JButton logoutBtn         = new JButton("Logout");

        manageStaffBtn.addActionListener(e -> {
            JFrame staffFrame = new JFrame("Scheduler Staff Management");
            staffFrame.setSize(600, 350);
            staffFrame.setLocationRelativeTo(null);
            staffFrame.setLayout(new BorderLayout());

            String[] columns = {"ID", "Username", "Role"};
            DefaultTableModel model = new DefaultTableModel(columns, 0) {
                public boolean isCellEditable(int r, int c) { return false; }
            };

            loadUsersToTable(model, "Scheduler");
            JTable table = new JTable(model);
            staffFrame.add(new JScrollPane(table), BorderLayout.CENTER);

            JPanel btnPanel = new JPanel();
            JButton addBtn    = new JButton("Add Scheduler");
            JButton deleteBtn = new JButton("Delete Scheduler");
            JButton closeBtn  = new JButton("Close");

            addBtn.addActionListener(ev -> {
                JTextField nameField = new JTextField();
                JTextField passField = new JTextField();

                Object[] fields = {
                        "Username:", nameField,
                        "Password:", passField
                };

                int result = JOptionPane.showConfirmDialog(staffFrame, fields,
                        "Add Scheduler", JOptionPane.OK_CANCEL_OPTION);

                if (result == JOptionPane.OK_OPTION) {
                    String name = nameField.getText().trim();
                    String pass = passField.getText().trim();

                    if (name.isEmpty() || pass.isEmpty()) {
                        JOptionPane.showMessageDialog(staffFrame, "Please fill in all fields.");
                        return;
                    }

                    LoginController lc = new LoginController();
                    if (lc.usernameExists(name)) {
                        JOptionPane.showMessageDialog(staffFrame, "Username already exists.");
                        return;
                    }

                    String newId = FileUtil.generateNextId(FilePaths.USERS, "U");
                    FileUtil.appendLine(FilePaths.USERS, newId + "," + name + "," + pass + ",Scheduler");
                    loadUsersToTable(model, "Scheduler");
                    JOptionPane.showMessageDialog(staffFrame, "Scheduler added successfully!");
                }
            });

            deleteBtn.addActionListener(ev -> {
                int selectedRow = table.getSelectedRow();
                if (selectedRow == -1) {
                    JOptionPane.showMessageDialog(staffFrame, "Please select a scheduler to delete.");
                    return;
                }

                String id   = (String) model.getValueAt(selectedRow, 0);
                String name = (String) model.getValueAt(selectedRow, 1);

                int confirm = JOptionPane.showConfirmDialog(staffFrame,
                        "Delete scheduler: " + name + "?",
                        "Confirm Delete", JOptionPane.YES_NO_OPTION);

                if (confirm == JOptionPane.YES_OPTION) {
                    deleteUserById(id);
                    loadUsersToTable(model, "Scheduler");
                    JOptionPane.showMessageDialog(staffFrame, "Scheduler deleted.");
                }
            });

            closeBtn.addActionListener(ev -> staffFrame.dispose());
            btnPanel.add(addBtn);
            btnPanel.add(deleteBtn);
            btnPanel.add(closeBtn);
            staffFrame.add(btnPanel, BorderLayout.SOUTH);
            staffFrame.setVisible(true);
        });

        manageUsersBtn.addActionListener(e -> {
            JFrame userFrame = new JFrame("User Management");
            userFrame.setSize(600, 350);
            userFrame.setLocationRelativeTo(null);
            userFrame.setLayout(new BorderLayout());

            String[] columns = {"ID", "Username", "Role"};
            DefaultTableModel model = new DefaultTableModel(columns, 0) {
                public boolean isCellEditable(int r, int c) { return false; }
            };

            loadAllUsersToTable(model);
            JTable table = new JTable(model);
            userFrame.add(new JScrollPane(table), BorderLayout.CENTER);

            JPanel btnPanel = new JPanel();
            JButton deleteBtn = new JButton("Block/Delete User");
            JButton closeBtn  = new JButton("Close");

            deleteBtn.addActionListener(ev -> {
                int selectedRow = table.getSelectedRow();
                if (selectedRow == -1) {
                    JOptionPane.showMessageDialog(userFrame, "Please select a user.");
                    return;
                }

                String id   = (String) model.getValueAt(selectedRow, 0);
                String name = (String) model.getValueAt(selectedRow, 1);

                if (id.equals(user.getId())) {
                    JOptionPane.showMessageDialog(userFrame, "You cannot delete your own account.");
                    return;
                }

                int confirm = JOptionPane.showConfirmDialog(userFrame,
                        "Delete user: " + name + "?",
                        "Confirm Delete", JOptionPane.YES_NO_OPTION);

                if (confirm == JOptionPane.YES_OPTION) {
                    deleteUserById(id);
                    loadAllUsersToTable(model);
                    JOptionPane.showMessageDialog(userFrame, "User deleted.");
                }
            });

            closeBtn.addActionListener(ev -> userFrame.dispose());
            btnPanel.add(deleteBtn);
            btnPanel.add(closeBtn);
            userFrame.add(btnPanel, BorderLayout.SOUTH);
            userFrame.setVisible(true);
        });

        manageBookingsBtn.addActionListener(e -> {
            JFrame bookFrame = new JFrame("All Bookings");
            bookFrame.setSize(800, 350);
            bookFrame.setLocationRelativeTo(null);
            bookFrame.setLayout(new BorderLayout());

            String[] columns = {"Booking ID", "Customer", "Hall", "Date", "Start", "End", "Cost (RM)", "Status"};
            DefaultTableModel model = new DefaultTableModel(columns, 0) {
                public boolean isCellEditable(int r, int c) { return false; }
            };

            for (Booking b : bookingController.getAllBookings()) {
                model.addRow(new Object[]{
                        b.getBookingId(), b.getCustomerName(), b.getHallName(),
                        b.getBookingDate(), b.getStartTime(), b.getEndTime(),
                        b.getTotalCost(), b.getStatus()
                });
            }

            JTable table = new JTable(model);
            bookFrame.add(new JScrollPane(table), BorderLayout.CENTER);

            JButton closeBtn = new JButton("Close");
            closeBtn.addActionListener(ev -> bookFrame.dispose());
            JPanel panel = new JPanel();
            panel.add(closeBtn);
            bookFrame.add(panel, BorderLayout.SOUTH);
            bookFrame.setVisible(true);
        });

        logoutBtn.addActionListener(e -> { new MainMenu(); dispose(); });

        add(manageStaffBtn);
        add(manageUsersBtn);
        add(manageBookingsBtn);
        add(logoutBtn);

        setVisible(true);
    }

    private void loadUsersToTable(DefaultTableModel model, String role) {
        model.setRowCount(0);
        List<String> lines = FileUtil.readLines(FilePaths.USERS);
        for (String line : lines) {
            String[] parts = line.split(",");
            if (parts.length >= 4 && parts[3].trim().equals(role)) {
                model.addRow(new Object[]{parts[0].trim(), parts[1].trim(), parts[3].trim()});
            }
        }
    }

    private void loadAllUsersToTable(DefaultTableModel model) {
        model.setRowCount(0);
        List<String> lines = FileUtil.readLines(FilePaths.USERS);
        for (String line : lines) {
            String[] parts = line.split(",");
            if (parts.length >= 4) {
                model.addRow(new Object[]{parts[0].trim(), parts[1].trim(), parts[3].trim()});
            }
        }
    }

    private void deleteUserById(String id) {
        List<String> lines = FileUtil.readLines(FilePaths.USERS);
        List<String> updated = new ArrayList<>();
        for (String line : lines) {
            String[] parts = line.split(",");
            if (!parts[0].trim().equals(id)) updated.add(line);
        }
        FileUtil.writeLines(FilePaths.USERS, updated);
    }
}