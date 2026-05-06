package view;

import controller.LoginController;
import model.User;
import javax.swing.*;
import java.awt.*;

public class LoginPanel extends JFrame {
    public LoginPanel() {
        setTitle("Login");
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

        JButton loginButton = new JButton("Login");
        JButton backButton  = new JButton("Back");

        loginButton.addActionListener(e -> {
            String username = userField.getText().trim();
            String password = new String(passField.getPassword()).trim();
            String role     = (String) roleCombo.getSelectedItem();

            userField.setBackground(Color.WHITE);
            passField.setBackground(Color.WHITE);

            if (username.isEmpty() && password.isEmpty()) {
                userField.setBackground(new Color(255, 200, 200));
                passField.setBackground(new Color(255, 200, 200));
                JOptionPane.showMessageDialog(this,
                        "Please enter your username and password.",
                        "Missing Fields", JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (username.isEmpty()) {
                userField.setBackground(new Color(255, 200, 200));
                JOptionPane.showMessageDialog(this,
                        "Please enter your username.",
                        "Missing Username", JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (password.isEmpty()) {
                passField.setBackground(new Color(255, 200, 200));
                JOptionPane.showMessageDialog(this,
                        "Please enter your password.",
                        "Missing Password", JOptionPane.WARNING_MESSAGE);
                return;
            }

            LoginController lc    = new LoginController();
            boolean usernameValid = lc.usernameExistsWithRole(username, role);
            User user             = usernameValid ? lc.login(username, password, role) : null;
            boolean passwordValid = user != null;

            if (!usernameValid) {
                userField.setBackground(new Color(255, 200, 200));
                JOptionPane.showMessageDialog(this,
                        "Username not found for the selected role.",
                        "Invalid Username", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (!passwordValid) {
                passField.setBackground(new Color(255, 200, 200));
                JOptionPane.showMessageDialog(this,
                        "Incorrect password. Please try again.",
                        "Wrong Password", JOptionPane.ERROR_MESSAGE);
                return;
            }

            dispose();
            if (role.equals("Customer"))           new CustomerDashboard(user);
            else if (role.equals("Scheduler"))     new ScheduleDashboard(user);
            else if (role.equals("Administrator")) new AdminPanel(user);
            else if (role.equals("Manager"))       new ManagerDashboard(user);
        });

        backButton.addActionListener(e -> {
            new MainMenu();
            dispose();
        });

        add(userLabel);   add(userField);
        add(passLabel);   add(passField);
        add(roleLabel);   add(roleCombo);
        add(loginButton); add(backButton);

        setVisible(true);
    }
}