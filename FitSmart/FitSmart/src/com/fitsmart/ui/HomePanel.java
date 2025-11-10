package com.fitsmart.ui;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.*;
import javax.swing.border.Border;

public class HomePanel extends JPanel {

    private JLabel welcomeMessage;  // ✅ Made this accessible for dynamic updates

    public HomePanel(JPanel cards, CardLayout layout) {
        setLayout(new BorderLayout());
        setBackground(new Color(25, 25, 25)); // Dark background for the whole panel

        // --- Header Panel ---
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setOpaque(false);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel appTitle = new JLabel("FitSmart");
        appTitle.setFont(new Font("Poppins", Font.BOLD, 32));
        appTitle.setForeground(Color.WHITE);
        headerPanel.add(appTitle, BorderLayout.WEST);

        // ✅ Store this label as a field so loadUser() can update it
        welcomeMessage = new JLabel("Your Personal Fitness Dashboard", SwingConstants.RIGHT);
        welcomeMessage.setFont(new Font("Poppins", Font.PLAIN, 16));
        welcomeMessage.setForeground(Color.LIGHT_GRAY);
        headerPanel.add(welcomeMessage, BorderLayout.EAST);

        add(headerPanel, BorderLayout.NORTH);

        // --- Main Dashboard Grid Panel ---
        JPanel dashboardGrid = new JPanel(new GridLayout(2, 2, 20, 20)); // 2x2 grid with spacing
        dashboardGrid.setOpaque(false);
        dashboardGrid.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        dashboardGrid.add(createFeatureCard("BMI Calculator", "Check your body mass index", "bmi", cards, layout));
        dashboardGrid.add(createFeatureCard("Diet Plan", "Create & manage your nutrition", "diet", cards, layout));
        dashboardGrid.add(createFeatureCard("Workout Plan", "Build & track your routines", "workout", cards, layout));
        dashboardGrid.add(createFeatureCard("Gym Accessories", "Explore essential gear", "accessories", cards, layout));

        add(dashboardGrid, BorderLayout.CENTER);

        // --- Footer with Logout Button ---
        JPanel footerPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        footerPanel.setOpaque(false);
        footerPanel.setBorder(BorderFactory.createEmptyBorder(0, 20, 10, 20));

        JButton logoutBtn = new JButton("Logout");
        logoutBtn.setFont(new Font("Poppins", Font.BOLD, 14));
        logoutBtn.setBackground(new Color(70, 70, 70));
        logoutBtn.setForeground(Color.WHITE);
        logoutBtn.setFocusPainted(false);
        logoutBtn.addActionListener(e -> layout.show(cards, "login"));
        footerPanel.add(logoutBtn);

        add(footerPanel, BorderLayout.SOUTH);
    }

    /**
     * ✅ Added this method so FitSmartApp can call it after login.
     */
    public void loadUser(int userId) {
        welcomeMessage.setText("Welcome, User ID: " + userId);
    }

    /**
     * Helper method to create a styled, clickable JPanel that acts as a navigation button.
     */
    private JPanel createFeatureCard(String title, String description, String cardName, JPanel cards, CardLayout layout) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(new Color(45, 45, 45));

        Border line = BorderFactory.createLineBorder(new Color(60, 60, 60));
        Border padding = BorderFactory.createEmptyBorder(20, 20, 20, 20);
        card.setBorder(BorderFactory.createCompoundBorder(line, padding));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Poppins", Font.BOLD, 20));
        titleLabel.setForeground(Color.WHITE);
        card.add(titleLabel, BorderLayout.NORTH);

        JLabel descLabel = new JLabel("<html>" + description + "</html>");
        descLabel.setFont(new Font("Poppins", Font.PLAIN, 14));
        descLabel.setForeground(Color.LIGHT_GRAY);
        card.add(descLabel, BorderLayout.CENTER);

        card.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                layout.show(cards, cardName);
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                card.setBackground(new Color(60, 60, 60)); // Hover effect
                card.setCursor(new Cursor(Cursor.HAND_CURSOR));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                card.setBackground(new Color(45, 45, 45)); // Revert to original color
                card.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
            }
        });

        return card;
    }
}
