package com.ckc.dao;

import com.ckc.model.Consumable;
import com.ckc.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO managing ingredient/consumable inventory levels and depletion metrics.
 *
 * @author Dhruv Malan
 */
public class ConsumableDAO {

    public List<Consumable> findAll() throws SQLException {
        List<Consumable> list = new ArrayList<>();
        String sql = "SELECT * FROM consumables ORDER BY consumable_id";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Consumable c = new Consumable();
                c.setConsumableId(rs.getInt("consumable_id"));
                c.setItemName(rs.getString("item_name"));
                c.setUnit(rs.getString("unit"));
                c.setCurrentStock(rs.getDouble("current_stock"));
                c.setDailyConsumptionRate(rs.getDouble("daily_consumption_rate"));
                c.setMinThreshold(rs.getDouble("min_threshold"));
                c.setCreditRatePerUnit(rs.getDouble("credit_rate_per_unit"));
                list.add(c);
            }
        }
        return list;
    }

    public Consumable findById(int id) throws SQLException {
        String sql = "SELECT * FROM consumables WHERE consumable_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Consumable c = new Consumable();
                    c.setConsumableId(rs.getInt("consumable_id"));
                    c.setItemName(rs.getString("item_name"));
                    c.setUnit(rs.getString("unit"));
                    c.setCurrentStock(rs.getDouble("current_stock"));
                    c.setDailyConsumptionRate(rs.getDouble("daily_consumption_rate"));
                    c.setMinThreshold(rs.getDouble("min_threshold"));
                    c.setCreditRatePerUnit(rs.getDouble("credit_rate_per_unit"));
                    return c;
                }
            }
        }
        return null;
    }

    public void adjustStock(int consumableId, double delta) throws SQLException {
        String sql = "UPDATE consumables SET current_stock = GREATEST(0, current_stock + ?) WHERE consumable_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDouble(1, delta);
            ps.setInt(2, consumableId);
            ps.executeUpdate();
        }
    }

    public void insertConsumable(Consumable c) throws SQLException {
        String sql = "INSERT INTO consumables (item_name, unit, current_stock, daily_consumption_rate, min_threshold, credit_rate_per_unit) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, c.getItemName());
            ps.setString(2, c.getUnit());
            ps.setDouble(3, c.getCurrentStock());
            ps.setDouble(4, c.getDailyConsumptionRate());
            ps.setDouble(5, c.getMinThreshold());
            ps.setDouble(6, c.getCreditRatePerUnit());
            ps.executeUpdate();
        }
    }
}
