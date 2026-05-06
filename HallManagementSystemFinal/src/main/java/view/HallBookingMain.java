package view;

import javax.swing.SwingUtilities;

public class HallBookingMain {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new MainMenu();
        });
    }
}