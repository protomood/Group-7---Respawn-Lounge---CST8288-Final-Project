package com.respawn.model;

/**
 * Concrete administrative role representing a Lounge-Tech who manages hardware and setup.
 *
 * @author Mahmoud Abou Salem
 * @version 1.0
 */
public class LoungeTech extends User {
    /**
     * Constructs a LoungeTech instance.
     *
     * @param userId        unique user ID
     * @param username      technician username
     * @param passwordHash  password credential
     * @param email         email address
     * @param creditBalance starting credit balance
     */
    public LoungeTech(int userId, String username, String passwordHash, String email, double creditBalance) {
        super(userId, username, passwordHash, email, creditBalance);
    }

    @Override
    public String getRole() { return "LOUNGE_TECH"; }
}
