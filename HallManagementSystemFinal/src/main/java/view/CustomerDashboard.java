package view;

import controller.BookingController;
import controller.HallController;
import model.*;
import util.FileUtil;
import util.FilePaths;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

public class CustomerDashboard extends JFrame {

    private User user;
    private HallController hallController = new HallController();
    private BookingController bookingController = new BookingController();

    public CustomerDashboard(User user) {
        this.user = user;
        setTitle(user.getDashboardTitle());
        setSize(400, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(6, 1, 10, 10));
        setLocationRelativeTo(null);

        JButton viewHallsBtn     = new JButton("View Halls");
        JButton bookHallBtn      = new JButton("Book Hall");
        JButton viewBookingsBtn  = new JButton("View Bookings");
        JButton cancelBookingBtn = new JButton("Cancel Booking");
        JButton raiseIssueBtn    = new JButton("Raise Issue");
        JButton logoutBtn        = new JButton("Logout");

        viewHallsBtn.addActionListener(e -> {
            JFrame hallFrame = new JFrame("Available Halls");
            hallFrame.setSize(600, 300);
            hallFrame.setLocationRelativeTo(null);
            hallFrame.setLayout(new BorderLayout());

            String[] columns = {"Hall ID", "Name", "Type", "Capacity", "Rate/hr (RM)", "Status"};
            DefaultTableModel model = new DefaultTableModel(columns, 0) {
                public boolean isCellEditable(int r, int c) { return false; }
            };

            for (Hall h : hallController.getAllHalls()) {
                model.addRow(new Object[]{
                        h.getHallId(), h.getHallName(), h.getHallType(),
                        h.getCapacity(), h.getRatePerHour(), h.getStatus()
                });
            }

            JTable table = new JTable(model);
            hallFrame.add(new JScrollPane(table), BorderLayout.CENTER);

            JButton closeBtn = new JButton("Close");
            closeBtn.addActionListener(ev -> hallFrame.dispose());
            JPanel panel = new JPanel();
            panel.add(closeBtn);
            hallFrame.add(panel, BorderLayout.SOUTH);
            hallFrame.setVisible(true);
        });

        bookHallBtn.addActionListener(e -> {
            List<Hall> available = new ArrayList<>();
            for (Hall h : hallController.getAllHalls()) {
                if (h.getStatus().equals("Available")) available.add(h);
            }

            if (available.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No halls available for booking.");
                return;
            }

            String[] hallNames = available.stream()
                    .map(h -> h.getHallId() + " - " + h.getHallName() + " (" + h.getHallType() + ")")
                    .toArray(String[]::new);

            JComboBox<String> hallCombo  = new JComboBox<>(hallNames);
            JTextField dateField         = new JTextField("YYYY-MM-DD");
            JTextField startField        = new JTextField("HH:MM");
            JTextField endField          = new JTextField("HH:MM");

            Object[] fields = {
                    "Select Hall:",  hallCombo,
                    "Date:",         dateField,
                    "Start Time:",   startField,
                    "End Time:",     endField
            };

            int result = JOptionPane.showConfirmDialog(this, fields,
                    "Book a Hall", JOptionPane.OK_CANCEL_OPTION);

            if (result == JOptionPane.OK_OPTION) {
                String date  = dateField.getText().trim();
                String start = startField.getText().trim();
                String end   = endField.getText().trim();

                if (date.isEmpty() || start.isEmpty() || end.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Please fill in all fields.");
                    return;
                }

                try {
                    LocalDate.parse(date);
                } catch (DateTimeParseException ex) {
                    JOptionPane.showMessageDialog(this, "Invalid date. Use YYYY-MM-DD.");
                    return;
                }

                Hall selectedHall = available.get(hallCombo.getSelectedIndex());

                int startHour, endHour;
                try {
                    startHour = Integer.parseInt(start.split(":")[0]);
                    endHour   = Integer.parseInt(end.split(":")[0]);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Invalid time. Use HH:MM format.");
                    return;
                }

                int hours = endHour - startHour;
                if (hours <= 0) {
                    JOptionPane.showMessageDialog(this, "End time must be after start time.");
                    return;
                }

                double cost = selectedHall.calculateCost(hours);

                int confirm = JOptionPane.showConfirmDialog(this,
                        "Hall:       " + selectedHall.getHallName() + "\n" +
                                "Date:       " + date + "\n" +
                                "Time:       " + start + " - " + end + "\n" +
                                "Hours:      " + hours + "\n" +
                                "Total Cost: RM " + cost + "\n\n" +
                                "Confirm booking?",
                        "Booking Summary", JOptionPane.YES_NO_OPTION);

                if (confirm == JOptionPane.YES_OPTION) {
                    String bookingId = bookingController.generateNextBookingId();
                    Booking booking  = new Booking(
                            bookingId, user.getId(), user.getName(),
                            selectedHall.getHallId(), selectedHall.getHallName(),
                            selectedHall.getHallType(), date, start, end,
                            cost, "Upcoming"
                    );
                    bookingController.addBooking(booking);
                    JOptionPane.showMessageDialog(this,
                            "Booking confirmed!\nBooking ID: " + bookingId);
                }
            }
        });

        viewBookingsBtn.addActionListener(e -> {
            JFrame bookFrame = new JFrame("My Bookings - " + user.getName());
            bookFrame.setSize(750, 300);
            bookFrame.setLocationRelativeTo(null);
            bookFrame.setLayout(new BorderLayout());

            String[] columns = {"Booking ID", "Hall", "Type", "Date", "Start", "End", "Cost (RM)", "Status"};
            DefaultTableModel model = new DefaultTableModel(columns, 0) {
                public boolean isCellEditable(int r, int c) { return false; }
            };

            for (Booking b : bookingController.getBookingsByCustomer(user.getId())) {
                model.addRow(new Object[]{
                        b.getBookingId(), b.getHallName(), b.getHallType(),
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

        cancelBookingBtn.addActionListener(e -> {
            List<Booking> upcoming = new ArrayList<>();
            for (Booking b : bookingController.getBookingsByCustomer(user.getId())) {
                if (b.getStatus().equals("Upcoming")) upcoming.add(b);
            }

            if (upcoming.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No upcoming bookings to cancel.");
                return;
            }

            String[] bookingList = upcoming.stream()
                    .map(b -> b.getBookingId() + " - " + b.getHallName() + " on " + b.getBookingDate())
                    .toArray(String[]::new);

            JComboBox<String> bookingCombo = new JComboBox<>(bookingList);
            int result = JOptionPane.showConfirmDialog(this,
                    new Object[]{"Select booking to cancel:", bookingCombo},
                    "Cancel Booking", JOptionPane.OK_CANCEL_OPTION);

            if (result == JOptionPane.OK_OPTION) {
                Booking selected    = upcoming.get(bookingCombo.getSelectedIndex());
                LocalDate bookingDate = LocalDate.parse(selected.getBookingDate());
                LocalDate today       = LocalDate.now();

                if (today.isAfter(bookingDate.minusDays(3))) {
                    JOptionPane.showMessageDialog(this,
                            "Cannot cancel. Must be at least 3 days before booking date.");
                    return;
                }

                bookingController.cancelBooking(selected.getBookingId());
                JOptionPane.showMessageDialog(this, "Booking cancelled successfully.");
            }
        });

        raiseIssueBtn.addActionListener(e -> {
            List<Booking> bookings = bookingController.getBookingsByCustomer(user.getId());

            if (bookings.isEmpty()) {
                JOptionPane.showMessageDialog(this, "You have no bookings to raise an issue for.");
                return;
            }

            String[] bookingList = bookings.stream()
                    .map(b -> b.getBookingId() + " - " + b.getHallName())
                    .toArray(String[]::new);

            JComboBox<String> bookingCombo = new JComboBox<>(bookingList);
            JTextField descField = new JTextField();

            Object[] fields = {
                    "Select Booking:", bookingCombo,
                    "Describe Issue:", descField
            };

            int result = JOptionPane.showConfirmDialog(this, fields,
                    "Raise Issue", JOptionPane.OK_CANCEL_OPTION);

            if (result == JOptionPane.OK_OPTION) {
                String description = descField.getText().trim();
                if (description.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Please describe the issue.");
                    return;
                }

                Booking selected = bookings.get(bookingCombo.getSelectedIndex());
                String issueId   = FileUtil.generateNextId(FilePaths.ISSUES, "I");
                Issue issue      = new Issue(
                        issueId, user.getId(), user.getName(),
                        selected.getHallId(), selected.getHallName(),
                        description
                );
                FileUtil.appendLine(FilePaths.ISSUES, issue.toFileString());
                JOptionPane.showMessageDialog(this,
                        "Issue raised successfully!\nIssue ID: " + issueId);
            }
        });

        logoutBtn.addActionListener(e -> { new MainMenu(); dispose(); });

        add(viewHallsBtn);
        add(bookHallBtn);
        add(viewBookingsBtn);
        add(cancelBookingBtn);
        add(raiseIssueBtn);
        add(logoutBtn);

        setVisible(true);
    }
}