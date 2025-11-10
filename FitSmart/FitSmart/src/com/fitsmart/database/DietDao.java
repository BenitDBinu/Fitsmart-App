package com.fitsmart.database;

import java.sql.*;

public class DietDao {
    public boolean saveDietPlan(int userId, String mealTime, String foodItem, int calories) {
        String query = "INSERT INTO diet_plans (user_id, meal_time, food_item, calories) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, userId);
            stmt.setString(2, mealTime);
            stmt.setString(3, foodItem);
            stmt.setInt(4, calories);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
