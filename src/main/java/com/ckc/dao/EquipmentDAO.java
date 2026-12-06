package com.ckc.dao;

import com.ckc.model.Equipment;
import com.ckc.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Handles database operations for kitchen equipment.
 *
 * @author Avin Malik
 */
public class EquipmentDAO {

    /**
     * Retrieves all kitchen equipment.
     *
     * @return list of equipment
     * @throws SQLException if a database error occurs
     */
    public List<Equipment> findAll() throws SQLException {
        List<Equipment> equipmentList = new ArrayList<>();
        String sql = "SELECT * FROM equipment";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                equipmentList.add(mapEquipment(rs));
            }
        }

        return equipmentList;
    }

    /**
     * Finds equipment by its ID.
     *
     * @param equipmentId equipment identifier
     * @return equipment or null if not found
     * @throws SQLException if a database error occurs
     */
    public Equipment findById(int equipmentId) throws SQLException {
        String sql = "SELECT * FROM equipment WHERE equipment_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, equipmentId);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapEquipment(rs);
                }
            }
        }

        return null;
    }

    /**
     * Registers new kitchen equipment.
     *
     * @param equipment equipment to register
     * @throws SQLException if a database error occurs
     */
    public void insertEquipment(Equipment equipment) throws SQLException {
        String sql = "INSERT INTO equipment "
                + "(asset_tag, make, model, category, "
                + "hourly_credit_rate, service_threshold_hours) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, equipment.getAssetTag());
            stmt.setString(2, equipment.getMake());
            stmt.setString(3, equipment.getModel());
            stmt.setString(4, equipment.getCategory());
            stmt.setDouble(5, equipment.getHourlyCreditRate());
            stmt.setDouble(6, equipment.getServiceThresholdHours());

            stmt.executeUpdate();
        }
    }

    /**
     * Updates equipment status and accumulated wear hours.
     *
     * @param equipmentId equipment identifier
     * @param status new equipment status
     * @param hours additional usage hours
     * @throws SQLException if a database error occurs
     */
    public void updateStatusAndWear(int equipmentId, String status,
                                    double hours) throws SQLException {
        String sql = "UPDATE equipment SET status = ?, "
                + "wear_hours = wear_hours + ? WHERE equipment_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, status);
            stmt.setDouble(2, hours);
            stmt.setInt(3, equipmentId);

            stmt.executeUpdate();
        }
    }

    /**
     * Converts a database record into an Equipment object.
     *
     * @param rs database result set
     * @return mapped equipment object
     * @throws SQLException if a database error occurs
     */
    private Equipment mapEquipment(ResultSet rs) throws SQLException {
        Equipment equipment = new Equipment();

        equipment.setEquipmentId(rs.getInt("equipment_id"));
        equipment.setAssetTag(rs.getString("asset_tag"));
        equipment.setMake(rs.getString("make"));
        equipment.setModel(rs.getString("model"));
        equipment.setCategory(rs.getString("category"));
        equipment.setHourlyCreditRate(rs.getDouble("hourly_credit_rate"));
        equipment.setStatus(rs.getString("status"));
        equipment.setWearHours(rs.getDouble("wear_hours"));
        equipment.setServiceThresholdHours(
                rs.getDouble("service_threshold_hours"));

        return equipment;
    }
}