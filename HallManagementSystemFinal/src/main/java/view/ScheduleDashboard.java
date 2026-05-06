package view;

import controller.HallController;
import controller.IssueController;
import model.*;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ScheduleDashboard extends JFrame {

    private User user;
    private HallController hallController   = new HallController();
    private IssueController issueController = new IssueController();

    public ScheduleDashboard(User user) {
        this.user = user;
        setTitle(user.getDashboardTitle());
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(4, 1, 10, 10));
        setLocationRelativeTo(null);

        JButton hallManagementBtn   = new JButton("Hall Management");
        JButton hallAvailabilityBtn = new JButton("Hall Availability");
        JButton maintenanceBtn      = new JButton("Maintenance");
        JButton logoutBtn           = new JButton("Logout");

        hallManagementBtn.addActionListener(e -> new HallManagement());

        hallAvailabilityBtn.addActionListener(e -> {
            JFrame availFrame = new JFrame("Hall Availability Schedule");
            availFrame.setSize(700, 400);
            availFrame.setLocationRelativeTo(null);
            availFrame.setLayout(new BorderLayout());

            String[] columns = {"Hall ID", "Name", "Type", "Status", "Start DateTime", "End DateTime", "Remarks"};
            DefaultTableModel model = new DefaultTableModel(columns, 0) {
                public boolean isCellEditable(int r, int c) { return false; }
            };

            JTable table = new JTable(model);
            loadHalls(model);

            JPanel btnPanel  = new JPanel();
            JButton setBtn   = new JButton("Set Availability");
            JButton closeBtn = new JButton("Close");

            setBtn.addActionListener(ev -> {
                int selectedRow = table.getSelectedRow();
                if (selectedRow == -1) {
                    JOptionPane.showMessageDialog(availFrame, "Please select a hall.");
                    return;
                }

                String hallId = (String) model.getValueAt(selectedRow, 0);

                JTextField startField  = new JTextField("YYYY-MM-DD HH:MM");
                JTextField endField    = new JTextField("YYYY-MM-DD HH:MM");
                JTextField remarkField = new JTextField();
                String[] statuses      = {"Available", "Unavailable"};
                JComboBox<String> statusCombo = new JComboBox<>(statuses);

                Object[] fields = {
                        "Status:",         statusCombo,
                        "Start DateTime:", startField,
                        "End DateTime:",   endField,
                        "Remarks:",        remarkField
                };

                int result = JOptionPane.showConfirmDialog(availFrame, fields,
                        "Set Hall Availability", JOptionPane.OK_CANCEL_OPTION);

                if (result == JOptionPane.OK_OPTION) {
                    String start   = startField.getText().trim();
                    String end     = endField.getText().trim();
                    String remarks = remarkField.getText().trim();
                    String status  = (String) statusCombo.getSelectedItem();

                    if (start.isEmpty() || end.isEmpty()) {
                        JOptionPane.showMessageDialog(availFrame, "Please fill in start and end date.");
                        return;
                    }

                    for (Hall hall : hallController.getAllHalls()) {
                        if (hall.getHallId().equals(hallId)) {
                            hall.setStatus(status);
                            hall.setStartDateTime(start);
                            hall.setEndDateTime(end);
                            hall.setRemarks(remarks);
                            hallController.updateHall(hall);
                            break;
                        }
                    }
                    loadHalls(model);
                    JOptionPane.showMessageDialog(availFrame, "Availability updated successfully!");
                }
            });

            closeBtn.addActionListener(ev -> availFrame.dispose());
            btnPanel.add(setBtn);
            btnPanel.add(closeBtn);

            availFrame.add(new JScrollPane(table), BorderLayout.CENTER);
            availFrame.add(btnPanel, BorderLayout.SOUTH);
            availFrame.setVisible(true);
        });

        maintenanceBtn.addActionListener(e -> {
            JFrame maintFrame = new JFrame("Maintenance Schedule");
            maintFrame.setSize(700, 400);
            maintFrame.setLocationRelativeTo(null);
            maintFrame.setLayout(new BorderLayout());

            String[] columns = {"Hall ID", "Name", "Type", "Status", "Start DateTime", "End DateTime", "Remarks"};
            DefaultTableModel model = new DefaultTableModel(columns, 0) {
                public boolean isCellEditable(int r, int c) { return false; }
            };

            JTable table = new JTable(model);
            loadHalls(model);

            JPanel btnPanel   = new JPanel();
            JButton schedBtn  = new JButton("Schedule Maintenance");
            JButton issuesBtn = new JButton("View My Assigned Issues");
            JButton closeBtn  = new JButton("Close");

            schedBtn.addActionListener(ev -> {
                int selectedRow = table.getSelectedRow();
                if (selectedRow == -1) {
                    JOptionPane.showMessageDialog(maintFrame, "Please select a hall.");
                    return;
                }

                String hallId = (String) model.getValueAt(selectedRow, 0);

                JTextField startField  = new JTextField("YYYY-MM-DD HH:MM");
                JTextField endField    = new JTextField("YYYY-MM-DD HH:MM");
                JTextField remarkField = new JTextField();

                Object[] fields = {
                        "Start DateTime:", startField,
                        "End DateTime:",   endField,
                        "Remarks:",        remarkField
                };

                int result = JOptionPane.showConfirmDialog(maintFrame, fields,
                        "Schedule Maintenance", JOptionPane.OK_CANCEL_OPTION);

                if (result == JOptionPane.OK_OPTION) {
                    String start   = startField.getText().trim();
                    String end     = endField.getText().trim();
                    String remarks = remarkField.getText().trim();

                    if (start.isEmpty() || end.isEmpty()) {
                        JOptionPane.showMessageDialog(maintFrame, "Please fill in start and end date.");
                        return;
                    }

                    for (Hall hall : hallController.getAllHalls()) {
                        if (hall.getHallId().equals(hallId)) {
                            hall.setStatus("Unavailable");
                            hall.setStartDateTime(start);
                            hall.setEndDateTime(end);
                            hall.setRemarks(remarks.isEmpty() ? "Under Maintenance" : remarks);
                            hallController.updateHall(hall);
                            break;
                        }
                    }
                    loadHalls(model);
                    JOptionPane.showMessageDialog(maintFrame, "Maintenance scheduled successfully!");
                }
            });

            issuesBtn.addActionListener(ev -> {
                JFrame issueFrame = new JFrame("My Assigned Issues");
                issueFrame.setSize(750, 350);
                issueFrame.setLocationRelativeTo(null);
                issueFrame.setLayout(new BorderLayout());

                String[] issueCols = {"Issue ID", "Customer", "Hall", "Description", "Status"};
                DefaultTableModel issueModel = new DefaultTableModel(issueCols, 0) {
                    public boolean isCellEditable(int r, int c) { return false; }
                };

                loadAssignedIssues(issueModel);
                JTable issueTable = new JTable(issueModel);

                JPanel issueBtnPanel  = new JPanel();
                JButton updateStatBtn = new JButton("Update Status");
                JButton closeIssueBtn = new JButton("Close");

                updateStatBtn.addActionListener(evv -> {
                    int selectedRow = issueTable.getSelectedRow();
                    if (selectedRow == -1) {
                        JOptionPane.showMessageDialog(issueFrame, "Please select an issue.");
                        return;
                    }

                    String issueId      = (String) issueModel.getValueAt(selectedRow, 0);
                    String currentStatus = (String) issueModel.getValueAt(selectedRow, 4);

                    String[] statuses = {"In Progress", "Done", "Closed", "Cancelled"};
                    JComboBox<String> statusCombo = new JComboBox<>(statuses);
                    statusCombo.setSelectedItem(currentStatus);

                    int result = JOptionPane.showConfirmDialog(issueFrame,
                            new Object[]{"Update status to:", statusCombo},
                            "Update Issue Status", JOptionPane.OK_CANCEL_OPTION);

                    if (result == JOptionPane.OK_OPTION) {
                        String newStatus = (String) statusCombo.getSelectedItem();
                        String hallId    = null;

                        for (Issue issue : issueController.getAllIssues()) {
                            if (issue.getIssueId().equals(issueId)) {
                                hallId = issue.getHallId();
                                issue.setStatus(newStatus);
                                issueController.updateIssue(issue);
                                break;
                            }
                        }

                        if ((newStatus.equals("Done") || newStatus.equals("Closed"))
                                && hallId != null) {
                            for (Hall hall : hallController.getAllHalls()) {
                                if (hall.getHallId().equals(hallId)) {
                                    hall.setStatus("Available");
                                    hall.setRemarks("");
                                    hallController.updateHall(hall);
                                    break;
                                }
                            }
                            JOptionPane.showMessageDialog(issueFrame,
                                    "Issue marked as " + newStatus + ".\nHall set back to Available.");
                        } else {
                            JOptionPane.showMessageDialog(issueFrame,
                                    "Status updated to: " + newStatus);
                        }

                        loadAssignedIssues(issueModel);
                    }
                });

                closeIssueBtn.addActionListener(evv -> issueFrame.dispose());
                issueBtnPanel.add(updateStatBtn);
                issueBtnPanel.add(closeIssueBtn);

                issueFrame.add(new JScrollPane(issueTable), BorderLayout.CENTER);
                issueFrame.add(issueBtnPanel, BorderLayout.SOUTH);
                issueFrame.setVisible(true);
            });

            closeBtn.addActionListener(ev -> maintFrame.dispose());
            btnPanel.add(schedBtn);
            btnPanel.add(issuesBtn);
            btnPanel.add(closeBtn);

            maintFrame.add(new JScrollPane(table), BorderLayout.CENTER);
            maintFrame.add(btnPanel, BorderLayout.SOUTH);
            maintFrame.setVisible(true);
        });

        logoutBtn.addActionListener(e -> { new MainMenu(); dispose(); });

        add(hallManagementBtn);
        add(hallAvailabilityBtn);
        add(maintenanceBtn);
        add(logoutBtn);

        setVisible(true);
    }

    private void loadHalls(DefaultTableModel model) {
        model.setRowCount(0);
        for (Hall hall : hallController.getAllHalls()) {
            model.addRow(new Object[]{
                    hall.getHallId(), hall.getHallName(), hall.getHallType(),
                    hall.getStatus(), hall.getStartDateTime(),
                    hall.getEndDateTime(), hall.getRemarks()
            });
        }
    }

    private void loadAssignedIssues(DefaultTableModel model) {
        model.setRowCount(0);
        for (Issue issue : issueController.getAllIssues()) {
            if (issue.getAssignedSchedulerId().equals(user.getId())) {
                model.addRow(new Object[]{
                        issue.getIssueId(), issue.getCustomerName(),
                        issue.getHallName(), issue.getDescription(),
                        issue.getStatus()
                });
            }
        }
    }
}