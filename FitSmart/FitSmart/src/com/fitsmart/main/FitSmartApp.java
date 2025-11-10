package com.fitsmart.main;

import com.fitsmart.ui.BMICalculatorPanel;
import com.fitsmart.ui.DietPlanPanel;
import com.fitsmart.ui.GymAccessoriesPanel;
import com.fitsmart.ui.HomePanel;
import com.fitsmart.ui.LoginPanel;
import com.fitsmart.ui.SignupPanel;
import com.fitsmart.ui.WorkoutPlannerPanel;
import java.awt.*;
import javax.swing.*;

public class FitSmartApp extends JFrame {
    
    public CardLayout cardLayout;
    public JPanel mainPanel;
    public HomePanel homePanel; // ✅ Make homePanel accessible

    public FitSmartApp() {
        setTitle("FitSmart Gym App 🏋️‍♂️");
        setSize(1200, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(true);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        // ✅ Initialize all panels
        LoginPanel loginPanel = new LoginPanel(this);
        SignupPanel signupPanel = new SignupPanel(this);
        homePanel = new HomePanel(mainPanel, cardLayout);
        WorkoutPlannerPanel workoutPanel = new WorkoutPlannerPanel(mainPanel, cardLayout);
        DietPlanPanel dietPanel = new DietPlanPanel(mainPanel, cardLayout);
        GymAccessoriesPanel gymPanel = new GymAccessoriesPanel(mainPanel, cardLayout);
        BMICalculatorPanel bmiPanel = new BMICalculatorPanel(mainPanel, cardLayout);

        // ✅ Add panels to mainPanel
        mainPanel.add(loginPanel, "login");
        mainPanel.add(signupPanel, "signup");
        mainPanel.add(homePanel, "home");
        mainPanel.add(workoutPanel, "workout");
        mainPanel.add(dietPanel, "diet");
        mainPanel.add(gymPanel, "accessories");
        mainPanel.add(bmiPanel, "bmi");

        add(mainPanel);
        setVisible(true);
    }

    // ✅ Add this method BELOW constructor but ABOVE main()
    public void showHomePanel(int userId) {
        System.out.println("Navigating to Home Panel for user: " + userId);
        if (homePanel != null) {
            homePanel.loadUser(userId); // optional: show username or id
        }
        cardLayout.show(mainPanel, "home");
    }
    public void showLoginPanel() {
    cardLayout.show(mainPanel, "login");
}

    public static void main(String[] args) {
        SwingUtilities.invokeLater(FitSmartApp::new);
    }
}
