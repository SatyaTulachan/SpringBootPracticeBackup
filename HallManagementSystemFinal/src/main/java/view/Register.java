package view;

import controller.LoginController;
import util.FileUtil;
import util.FilePaths;
import javax.swing.*;
import java.awt.*;

public class Register extends JFrame {
    public Register() {
        setTitle("Register New User");
        setSize(350, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(4, 2, 10, 10));
        setLocationRelativeTo(null);

        JLabel userLabel = new JLabel("Username:");
        JTextField userField = new JTextField();

        JLabel passLabel = new JLabel("Password:");
        JPasswordField passField = new JPasswordField();

        JLabel roleLabel = new JLabel("Role:");
        String[] roles = {"Customer", "Scheduler", "Administrator", "Manager"};
        JComboBox<String> roleCombo = new JComboBox<>(roles);

        JButton registerButton = new JButton("Register");
        JButton backButton     = new JButton("Back");

        registerButton.addActionListener(e -> {
            String username = userField.getText().trim().toLowerCase();
            String password = new String(passField.getPassword()).trim().toLowerCase();
            String role     = (String) roleCombo.getSelectedItem();

            if (username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Please fill in all fields.",
                        "Missing Fields", JOptionPane.WARNING_MESSAGE);
                return;
            }

            LoginController lc = new LoginController();
            if (lc.usernameExists(username)) {
                JOptionPane.showMessageDialog(this,
                        "Username already taken.",
                        "Registration Failed", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String newId = FileUtil.generateNextId(FilePaths.USERS, "U");
            FileUtil.appendLine(FilePaths.USERS, newId + "," + username + "," + password + "," + role);

            JOptionPane.showMessageDialog(this, "Registration Successful! You can now login.");
            new MainMenu();
            dispose();
        });

        backButton.addActionListener(e -> {
            new MainMenu();
            dispose();
        });

        add(userLabel);      add(userField);
        add(passLabel);      add(passField);
        add(roleLabel);      add(roleCombo);
        add(registerButton); add(backButton);

        setVisible(true);
    }
}