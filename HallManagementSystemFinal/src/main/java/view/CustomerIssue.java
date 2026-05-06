package view;

import controller.IssueController;
import model.Issue;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class CustomerIssue extends JFrame {

    private IssueController issueController = new IssueController();

    public CustomerIssue() {
        setTitle("Customer Issues");
        setSize(700, 350);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);

        String[] columns = {"Issue ID", "Customer", "Hall", "Description", "Status", "Assigned To"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };

        loadIssues(model);

        JTable table = new JTable(model);

        JButton closeBtn = new JButton("Close");
        closeBtn.addActionListener(e -> dispose());

        JPanel btnPanel = new JPanel();
        btnPanel.add(closeBtn);

        add(new JScrollPane(table), BorderLayout.CENTER);
        add(btnPanel, BorderLayout.SOUTH);

        setVisible(true);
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