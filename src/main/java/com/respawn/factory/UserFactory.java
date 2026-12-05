package com.respawn.factory;

import com.respawn.model.*;

/**
 * Simple Factory Pattern: Centralizes instantiation of concrete {@link User} subclasses
 * based on role strings retrieved from forms or database records.
 *
 * @author Mahmoud Abou Salem
 * @version 1.0
 */
public class UserFactory {

    /**
     * Creates and returns the appropriate {@link User} subtype for the given role.
     *
     * @param role         role identifier ("PLAYER", "COACH", or "LOUNGE_TECH")
     * @param userId       unique database ID
     * @param username     user login name
     * @param passwordHash password credential
     * @param email        user email
     * @param balance      initial credit balance
     * @return concrete {@link User} instance
     * @throws IllegalArgumentException if the role is null or unrecognized
     */
    public static User createUser(String role, int userId, String username, String passwordHash, String email, double balance) {
        if (role == null) {
            throw new IllegalArgumentException("Role cannot be null");
        }
        return switch (role.toUpperCase()) {
            case "PLAYER" -> new Player(userId, username, passwordHash, email, balance);
            case "COACH" -> new Coach(userId, username, passwordHash, email, balance);
            case "LOUNGE_TECH" -> new LoungeTech(userId, username, passwordHash, email, balance);
            default -> throw new IllegalArgumentException("Unknown role: " + role);
        };
    }
}
