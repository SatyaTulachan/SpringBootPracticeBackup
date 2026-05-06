package view;

import controller.HallController;
import model.*;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class HallManagement extends JFrame {

    private HallController hallController = new HallController();
    private JTable hallTable;
    private DefaultTableModel tableModel;

    public HallManagement() {
        setTitle("Hall Management");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);

        String[] columns = {"Hall ID", "Name", "Type", "Capacity", "Rate/hr (RM)", "Status"};
        tableModel = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int row, int col) { return false; }
        };
        hallTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(hallTable);

        JPanel buttonPanel = new JPanel();
        JButton addBtn    = new JButton("Add Hall");
        JButton editBtn   = new JButton("Edit Hall");
        JButton deleteBtn = new JButton("Delete Hall");
        JButton closeBtn  = new JButton("Close");

        buttonPanel.add(addBtn);
        buttonPanel.add(editBtn);
        buttonPanel.add(deleteBtn);
        buttonPanel.add(closeBtn);

        loadHalls();

        addBtn.addActionListener(e -> {
            JTextField nameField = new JTextField();
            String[] types = {"Auditorium", "Banquet Hall", "Meeting Room"};
            JComboBox<String> typeCombo = new JComboBox<>(types);

            Object[] fields = {
                    "Hall Name:", nameField,
                    "Hall Type:", typeCombo
            };

            int result = JOptionPane.showConfirmDialog(this, fields,
                    "Add New Hall", JOptionPane.OK_CANCEL_OPTION);

            if (result == JOptionPane.OK_OPTION) {
                String name = nameField.getText().trim();
                String type = (String) typeCombo.getSelectedItem();

                if (name.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Hall name cannot be empty.");
                    return;
                }

                String newId = hallController.generateNextHallId();
                Hall hall = null;
                switch (type) {
                    case "Auditorium":   hall = new Auditorium(newId, name);  break;
                    case "Banquet Hall": hall = new BanquetHall(newId, name); break;
                    case "Meeting Room": hall = new MeetingRoom(newId, name); break;
                }

                hallController.addHall(hall);
                loadHalls();
                JOptionPane.showMessageDialog(this, "Hall added successfully!");
            }
        });

        editBtn.addActionListener(e -> {
            int selectedRow = hallTable.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Please select a hall to edit.");
                return;
            }

            String hallId        = (String) tableModel.getValueAt(selectedRow, 0);
            String currentName   = (String) tableModel.getValueAt(selectedRow, 1);
            String currentStatus = (String) tableModel.getValueAt(selectedRow, 5);

            JTextField nameField   = new JTextField(currentName);
            JTextField remarkField = new JTextField();
            String[] statuses      = {"Available", "Unavailable"};
            JComboBox<String> statusCombo = new JComboBox<>(statuses);
            statusCombo.setSelectedItem(currentStatus);

            Object[] fields = {
                    "Hall Name:", nameField,
                    "Status:",    statusCombo,
                    "Remarks:",   remarkField
            };

            int result = JOptionPane.showConfirmDialog(this, fields,
                    "Edit Hall", JOptionPane.OK_CANCEL_OPTION);

            if (result == JOptionPane.OK_OPTION) {
                List<Hall> halls = hallController.getAllHalls();
                for (Hall hall : halls) {
                    if (hall.getHallId().equals(hallId)) {
                        hall.setHallName(nameField.getText().trim());
                        hall.setStatus((String) statusCombo.getSelectedItem());
                        hall.setRemarks(remarkField.getText().trim());
                        hallController.updateHall(hall);
                        break;
                    }
                }
                loadHalls();
                JOptionPane.showMessageDialog(this, "Hall updated successfully!");
            }
        });

        deleteBtn.addActionListener(e -> {
            int selectedRow = hallTable.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Please select a hall to delete.");
                return;
            }

            String hallId   = (String) tableModel.getValueAt(selectedRow, 0);
            String hallName = (String) tableModel.getValueAt(selectedRow, 1);

            int confirm = JOptionPane.showConfirmDialog(this,
                    "Are you sure you want to delete: " + hallName + "?",
                    "Confirm Delete", JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                hallController.deleteHall(hallId);
                loadHalls();
                JOptionPane.showMessageDialog(this, "Hall deleted successfully!");
            }
        });

        closeBtn.addActionListener(e -> dispose());

        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    private void loadHalls() {
        tableModel.setRowCount(0);
        List<Hall> halls = hallController.getAllHalls();
        for (Hall hall : halls) {
            tableModel.addRow(new Object[]{
                    hall.getHallId(),
                    hall.getHallName(),
                    hall.getHallType(),
                    hall.getCapacity(),
                    hall.getRatePerHour(),
                    hall.getStatus()
            });
        };
    };
};