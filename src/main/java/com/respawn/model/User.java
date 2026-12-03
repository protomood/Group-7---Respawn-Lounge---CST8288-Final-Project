package com.respawn.model;

/**
 * Abstract base domain class representing a registered member in Respawn Lounge.
 *
 * @author Mahmoud Abou Salem
 * @version 1.0
 */
public abstract class User {
    protected int userId;
    protected String username;
    protected String passwordHash;
    protected String email;
    protected double creditBalance;

    /**
     * Constructs a new User with core identity and balance properties.
     *
     * @param userId        unique database primary key
     * @param username      login handle
     * @param passwordHash  stored password credential
     * @param email         member email address
     * @param creditBalance current lounge credit balance
     */
    public User(int userId, String username, String passwordHash, String email, double creditBalance) {
        this.userId = userId;
        this.username = username;
        this.passwordHash = passwordHash;
        this.email = email;
        this.creditBalance = creditBalance;
    }

    /**
     * Returns the role identifier string for RBAC authorization.
     *
     * @return role name (e.g., PLAYER, COACH, LOUNGE_TECH)
     */
    public abstract String getRole();

    /**
     * Adjusts the user's current credit balance by adding or subtracting credits.
     *
     * @param delta positive value for credits earned, negative for debits
     */
    public void updateBalance(double delta) {
        this.creditBalance += delta;
    }

    /** @return the user's unique ID */
    public int getUserId() { return userId; }
    /** @param userId sets the user's unique ID */
    public void setUserId(int userId) { this.userId = userId; }
    /** @return the username */
    public String getUsername() { return username; }
    /** @return the stored password hash */
    public String getPasswordHash() { return passwordHash; }
    /** @return the user's email address */
    public String getEmail() { return email; }
    /** @return current lounge credit balance */
    public double getCreditBalance() { return creditBalance; }
    /** @param creditBalance updates the credit balance */
    public void setCreditBalance(double creditBalance) { this.creditBalance = creditBalance; }
}
