package com.fitsmart.database;

import java.sql.*;

public class AccessoriesDao {
    public boolean addAccessory(String name, double price, String description) {
        String query = "INSERT INTO gym_accessories (accessory_name, price, description) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, name);
            stmt.setDouble(2, price);
            stmt.setString(3, description);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
