package com.fitsmart.ui;

import com.fitsmart.database.UserDAO;
import com.fitsmart.main.FitSmartApp;
import java.awt.*;
import javax.swing.*;

public class SignupPanel extends JPanel {

    public SignupPanel(FitSmartApp app) {
        setLayout(new BorderLayout());
        setBackground(new Color(25, 25, 25)); // Dark background

        JLabel title = new JLabel("Create New Account", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(new Color(0, 153, 255)); // Bright blue for contrast
        add(title, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(new Color(25, 25, 25)); // Match dark theme
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.anchor = GridBagConstraints.WEST;

        JLabel nameLabel = new JLabel("Name:");
        JLabel emailLabel = new JLabel("Email:");
        JLabel phoneLabel = new JLabel("Phone:");
        JLabel passwordLabel = new JLabel("Password:");

        nameLabel.setForeground(Color.WHITE);
        emailLabel.setForeground(Color.WHITE);
        phoneLabel.setForeground(Color.WHITE);
        passwordLabel.setForeground(Color.WHITE);

        JTextField nameField = new JTextField(15);
        JTextField emailField = new JTextField(15);
        JTextField phoneField = new JTextField(15);
        JPasswordField passwordField = new JPasswordField(15);

        // Field styling for dark mode
        Color fieldBg = new Color(45, 45, 45);
        Color fieldBorder = Color.GRAY;

        nameField.setBackground(fieldBg);
        nameField.setForeground(Color.WHITE);
        nameField.setCaretColor(Color.WHITE);
        nameField.setBorder(BorderFactory.createLineBorder(fieldBorder));

        emailField.setBackground(fieldBg);
        emailField.setForeground(Color.WHITE);
        emailField.setCaretColor(Color.WHITE);
        emailField.setBorder(BorderFactory.createLineBorder(fieldBorder));

        phoneField.setBackground(fieldBg);
        phoneField.setForeground(Color.WHITE);
        phoneField.setCaretColor(Color.WHITE);
        phoneField.setBorder(BorderFactory.createLineBorder(fieldBorder));

        passwordField.setBackground(fieldBg);
        passwordField.setForeground(Color.WHITE);
        passwordField.setCaretColor(Color.WHITE);
        passwordField.setBorder(BorderFactory.createLineBorder(fieldBorder));

        JButton signupBtn = new JButton("Create Account");
        JButton backBtn = new JButton("Back to Login");

        signupBtn.setBackground(new Color(0, 102, 204));
        signupBtn.setForeground(Color.WHITE);
        signupBtn.setFocusPainted(false);
        signupBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));

        backBtn.setBackground(new Color(100, 100, 100));
        backBtn.setForeground(Color.WHITE);
        backBtn.setFocusPainted(false);
        backBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));

        gbc.gridx = 0; gbc.gridy = 0; formPanel.add(nameLabel, gbc);
        gbc.gridx = 1; formPanel.add(nameField, gbc);
        gbc.gridx = 0; gbc.gridy = 1; formPanel.add(emailLabel, gbc);
        gbc.gridx = 1; formPanel.add(emailField, gbc);
        gbc.gridx = 0; gbc.gridy = 2; formPanel.add(phoneLabel, gbc);
        gbc.gridx = 1; formPanel.add(phoneField, gbc);
        gbc.gridx = 0; gbc.gridy = 3; formPanel.add(passwordLabel, gbc);
        gbc.gridx = 1; formPanel.add(passwordField, gbc);

        gbc.gridy = 4; gbc.gridx = 0; gbc.gridwidth = 2; gbc.anchor = GridBagConstraints.CENTER;
        JPanel btnPanel = new JPanel();
        btnPanel.setBackground(new Color(25, 25, 25)); // Dark background
        btnPanel.add(signupBtn);
        btnPanel.add(backBtn);
        formPanel.add(btnPanel, gbc);

        add(formPanel, BorderLayout.CENTER);

        signupBtn.addActionListener(e -> {
            String name = nameField.getText().trim();
            String email = emailField.getText().trim();
            String phone = phoneField.getText().trim();
            String password = new String(passwordField.getPassword()).trim();

            if (name.isEmpty() || email.isEmpty() || phone.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(this, "All fields are required.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            UserDAO dao = new UserDAO();
            boolean success = dao.createUser(name, email, phone, password);

            if (success) {
                JOptionPane.showMessageDialog(this, "Account created successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                app.showLoginPanel();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to create account. Email or phone may already exist.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        backBtn.addActionListener(e -> app.showLoginPanel());
    }
}
