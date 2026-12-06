package com.ckc.dao;

import com.ckc.model.UsageSession;
import com.ckc.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO for logging equipment check-ins, check-outs, and active usage sessions.
 *
 * @author Dhruv Malan
 */
public class SessionDAO {

    public void saveSession(UsageSession s) throws SQLException {
        String sql = "INSERT INTO usage_sessions (user_id, equipment_id, check_in_time, check_out_time, elapsed_hours, consumable_used, consumable_qty, total_debit, status) VALUES (?, ?, NOW(), NOW(), ?, ?, ?, ?, 'COMPLETED')";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, s.getUserId());
            ps.setInt(2, s.getEquipmentId());
            ps.setDouble(3, s.getElapsedHours());
            ps.setString(4, s.getConsumableUsed());
            ps.setDouble(5, s.getConsumableQty());
            ps.setDouble(6, s.getTotalDebit());
            ps.executeUpdate();
        }
    }

    public List<UsageSession> findRecentSessions() throws SQLException {
        List<UsageSession> list = new ArrayList<>();
        String sql = "SELECT * FROM usage_sessions ORDER BY session_id DESC LIMIT 15";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                UsageSession s = new UsageSession();
                s.setSessionId(rs.getInt("session_id"));
                s.setUserId(rs.getInt("user_id"));
                s.setEquipmentId(rs.getInt("equipment_id"));
                s.setElapsedHours(rs.getDouble("elapsed_hours"));
                s.setConsumableUsed(rs.getString("consumable_used"));
                s.setConsumableQty(rs.getDouble("consumable_qty"));
                s.setTotalDebit(rs.getDouble("total_debit"));
                s.setStatus(rs.getString("status"));
                list.add(s);
            }
        }
        return list;
    }
}
