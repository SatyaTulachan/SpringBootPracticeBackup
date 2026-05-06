package view;

import javax.swing.*;
import java.awt.*;

public class MainMenu extends JFrame {
    public MainMenu() {
        setTitle("Hall Booking Management System");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(4, 1, 10, 10));
        setLocationRelativeTo(null);

        JLabel titleLabel = new JLabel("Welcome to Hall Booking System", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));

        JButton loginButton = new JButton("Login");
        JButton registerButton = new JButton("Register");
        JButton exitButton = new JButton("Exit");

        loginButton.addActionListener(e -> {
            new LoginPanel();
            dispose();
        });

        registerButton.addActionListener(e -> {
            new Register();
            dispose();
        });

        exitButton.addActionListener(e -> System.exit(0));

        add(titleLabel);
        add(loginButton);
        add(registerButton);
        add(exitButton);

        setVisible(true);
    }
}