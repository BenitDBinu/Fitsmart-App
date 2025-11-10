package com.fitsmart.database;

import java.sql.*;

public class WorkoutDao {
    public boolean saveWorkout(int userId, String exerciseName, int duration, int caloriesBurned) {
        String query = "INSERT INTO workout_plans (user_id, exercise_name, duration_minutes, calories_burned) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, userId);
            stmt.setString(2, exerciseName);
            stmt.setInt(3, duration);
            stmt.setInt(4, caloriesBurned);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
