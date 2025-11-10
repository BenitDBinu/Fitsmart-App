package com.fitsmart.database;

import java.sql.*;

public class BMIDao {
    public boolean saveBMI(int userId, double height, double weight, double bmi) {
        String query = "INSERT INTO bmi_records (user_id, height, weight, bmi) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, userId);
            stmt.setDouble(2, height);
            stmt.setDouble(3, weight);
            stmt.setDouble(4, bmi);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
