package com.ckc.dao;

import com.ckc.model.LedgerTransaction;
import com.ckc.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO handling monthly credit/debit ledger entries and 10-day settlement queries.
 *
 * @author Dhruv Malan
 */
public class LedgerDAO {

    public void recordTransaction(LedgerTransaction tx) throws SQLException {
        String sql = "INSERT INTO ledger_transactions (user_id, type, activity_category, description, amount, billing_month, settled) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, tx.getUserId());
            ps.setString(2, tx.getType());
            ps.setString(3, tx.getActivityCategory());
            ps.setString(4, tx.getDescription());
            ps.setDouble(5, tx.getAmount());
            ps.setString(6, tx.getBillingMonth());
            ps.setBoolean(7, tx.isSettled());
            ps.executeUpdate();
        }
    }

    public List<LedgerTransaction> findByUser(int userId) throws SQLException {
        List<LedgerTransaction> list = new ArrayList<>();
        String sql = "SELECT * FROM ledger_transactions WHERE user_id = ? ORDER BY created_at DESC";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    LedgerTransaction tx = new LedgerTransaction();
                    tx.setTransactionId(rs.getInt("transaction_id"));
                    tx.setUserId(rs.getInt("user_id"));
                    tx.setType(rs.getString("type"));
                    tx.setActivityCategory(rs.getString("activity_category"));
                    tx.setDescription(rs.getString("description"));
                    tx.setAmount(rs.getDouble("amount"));
                    tx.setBillingMonth(rs.getString("billing_month"));
                    tx.setSettled(rs.getBoolean("settled"));
                    tx.setCreatedAt(rs.getTimestamp("created_at"));
                    list.add(tx);
                }
            }
        }
        return list;
    }

    public double getUnsettledDebitTotal(int userId) throws SQLException {
        String sql = "SELECT COALESCE(SUM(amount), 0) FROM ledger_transactions WHERE user_id = ? AND type = 'DEBIT' AND settled = FALSE";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getDouble(1);
            }
        }
        return 0.0;
    }
}
