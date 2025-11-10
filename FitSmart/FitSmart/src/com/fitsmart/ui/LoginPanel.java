package com.fitsmart.ui;

import com.fitsmart.database.UserDAO;
import com.fitsmart.main.FitSmartApp;
import java.awt.*;
import java.util.Optional;
import javax.swing.*;

public class LoginPanel extends JPanel {

    private JTextField emailField;
    private JPasswordField passwordField;

    public LoginPanel(FitSmartApp app) {
        setLayout(new BorderLayout());
        setBackground(new Color(25, 25, 25));

        JLabel title = new JLabel("FitSmart Login", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setForeground(new Color(0, 102, 204));
        title.setBorder(BorderFactory.createEmptyBorder(40, 0, 20, 0));
        add(title, BorderLayout.NORTH);

        // Center form panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(new Color(25, 25, 25));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel emailLabel = new JLabel("Email:");
        JLabel passwordLabel = new JLabel("Password:");
        emailLabel.setFont(new Font("Arial", Font.PLAIN, 15));
        passwordLabel.setFont(new Font("Arial", Font.PLAIN, 15));

        emailLabel.setForeground(Color.WHITE); // White text
        passwordLabel.setForeground(Color.WHITE); // White text

        emailField = new JTextField(15);
        passwordField = new JPasswordField(15);

        gbc.gridx = 0;
        gbc.gridy = 0;
        formPanel.add(emailLabel, gbc);

        gbc.gridx = 1;
        formPanel.add(emailField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        formPanel.add(passwordLabel, gbc);

        gbc.gridx = 1;
        formPanel.add(passwordField, gbc);

        add(formPanel, BorderLayout.CENTER);

        // Buttons panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(25, 25, 25));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 40, 0));

        JButton loginButton = new JButton("Login");
        loginButton.setBackground(new Color(0, 102, 204));
        loginButton.setForeground(Color.WHITE);
        loginButton.setFont(new Font("Arial", Font.BOLD, 15));
        loginButton.setPreferredSize(new Dimension(130, 35));

        JButton signupButton = new JButton("Create Account");
        signupButton.setBackground(Color.GRAY);
        signupButton.setForeground(Color.WHITE);
        signupButton.setFont(new Font("Arial", Font.BOLD, 15));
        signupButton.setPreferredSize(new Dimension(150, 35));

        buttonPanel.add(loginButton);
        buttonPanel.add(signupButton);

        add(buttonPanel, BorderLayout.SOUTH);

        // ✅ Login button logic
        loginButton.addActionListener(e -> {
            String id = emailField.getText().trim();
            String pw = new String(passwordField.getPassword()).trim();

            if (id.isEmpty() || pw.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            UserDAO dao = new UserDAO();
            Optional<Integer> userId = dao.validateLogin(id, pw);

            if (userId.isPresent()) {
                JOptionPane.showMessageDialog(this, "Login successful!");
                app.showHomePanel(userId.get()); // ✅ Correct navigation
            } else {
                JOptionPane.showMessageDialog(this, "Invalid email or password!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        // ✅ Create Account button logic
        signupButton.addActionListener(e -> app.cardLayout.show(app.mainPanel, "signup"));
    }
}
