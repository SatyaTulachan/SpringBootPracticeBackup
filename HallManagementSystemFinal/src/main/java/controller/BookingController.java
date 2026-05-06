package controller;

import model.Booking;
import util.FileUtil;
import util.FilePaths;

import java.util.ArrayList;
import java.util.List;

public class BookingController {

    public List<Booking> getAllBookings() {
        List<Booking> bookings = new ArrayList<>();
        List<String> lines = FileUtil.readLines(FilePaths.BOOKINGS);

        for (String line : lines) {
            String[] parts = line.split(",");
            if (parts.length < 11) continue;

            bookings.add(new Booking(
                    parts[0].trim(),
                    parts[1].trim(),
                    parts[2].trim(),
                    parts[3].trim(),
                    parts[4].trim(),
                    parts[5].trim(),
                    parts[6].trim(),
                    parts[7].trim(),
                    parts[8].trim(),
                    Double.parseDouble(parts[9].trim()),
                    parts[10].trim()
            ));
        }
        return bookings;
    }

    public List<Booking> getBookingsByCustomer(String customerId) {
        List<Booking> result = new ArrayList<>();
        for (Booking b : getAllBookings()) {
            if (b.getCustomerId().equals(customerId)) {
                result.add(b);
            }
        }
        return result;
    }

    public void addBooking(Booking booking) {
        FileUtil.appendLine(FilePaths.BOOKINGS, booking.toFileString());
    }

    public void cancelBooking(String bookingId) {
        List<String> lines = FileUtil.readLines(FilePaths.BOOKINGS);
        List<String> updated = new ArrayList<>();
        for (String line : lines) {
            String[] parts = line.split(",");
            if (parts[0].trim().equals(bookingId)) {
                parts[10] = "Cancelled";
                updated.add(String.join(",", parts));
            } else {
                updated.add(line);
            }
        }
        FileUtil.writeLines(FilePaths.BOOKINGS, updated);
    }

    public String generateNextBookingId() {
        return FileUtil.generateNextId(FilePaths.BOOKINGS, "B");
    }
}