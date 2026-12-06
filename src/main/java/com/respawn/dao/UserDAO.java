// UserDAO.java
package com.respawn.dao;

import com.respawn.factory.UserFactory;
import com.respawn.model.User;
import com.respawn.util.DBConnection;
import java.sql.*;

/**
 * DAO Pattern: Handles SQL persistence and authentication queries for {@link User} entities.
 *
 * @author Avin Malik
 * @version 1.0
 */
public class UserDAO {
    /**
     * Validates user credentials against MySQL and returns a role-specific {@link User}.
     *
     * @param username login username
     * @param password login password
     * @return authenticated {@link User} or null if credentials do not match
     * @throws SQLException if database query fails
     */
    public User authenticate(String username, String password) throws SQLException {
        String sql = "SELECT * FROM users WHERE username = ? AND password_hash = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, password);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return UserFactory.createUser(
                        rs.getString("role"),
                        rs.getInt("user_id"),
                        rs.getString("username"),
                        rs.getString("password_hash"),
                        rs.getString("email"),
                        rs.getDouble("credit_balance")
                    );
                }
            }
        }
        return null;
    }

    /**
     * Inserts a new user account with an initial 50-credit welcome balance.
     *
     * @param username desired username
     * @param password account password
     * @param email    contact email
     * @param role     assigned role
     * @throws SQLException if insert fails
     */
    public void register(String username, String password, String email, String role) throws SQLException {
        String sql = "INSERT INTO users (username, password_hash, email, role, credit_balance) VALUES (?, ?, ?, ?, 50.00)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, password);
            ps.setString(3, email);
            ps.setString(4, role);
            ps.executeUpdate();
        }
    }

    /**
     * Updates a user's stored credit balance in the database.
     *
     * @param userId     user ID
     * @param newBalance updated balance
     * @throws SQLException if update fails
     */
    public void updateBalance(int userId, double newBalance) throws SQLException {
        String sql = "UPDATE users SET credit_balance = ? WHERE user_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDouble(1, newBalance);
            ps.setInt(2, userId);
            ps.executeUpdate();
        }
    }
}
