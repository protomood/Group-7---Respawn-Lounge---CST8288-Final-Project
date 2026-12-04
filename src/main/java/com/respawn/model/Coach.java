package com.respawn.model;

/**
 * Concrete user role representing an e-sports Coach who hosts training clinics.
 *
 * @author Mahmoud Abou Salem
 * @version 1.0
 */
public class Coach extends User {
    /**
     * Constructs a Coach instance.
     *
     * @param userId        unique user ID
     * @param username      coach username
     * @param passwordHash  password credential
     * @param email         email address
     * @param creditBalance starting credit balance
     */
    public Coach(int userId, String username, String passwordHash, String email, double creditBalance) {
        super(userId, username, passwordHash, email, creditBalance);
    }

    @Override
    public String getRole() { return "COACH"; }
}
