package com.ckc.model;

/**
 * Abstract base class representing a Community Kitchen Co-op member.
 *
 * @author Mahmoud Abou Salem
 */
public abstract class User {
    private int userId;
    private String name;
    private String email;
    private String passwordHash;
    private double creditBalance;

    public User() {}

    public User(int userId, String name, String email, String passwordHash, double creditBalance) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.passwordHash = passwordHash;
        this.creditBalance = creditBalance;
    }

    /** Returns the role identifier (USER, TRAINER, KITCHEN_TECH). */
    public abstract String getRole();

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPasswordHash() { return passwordHash; }
    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }
    public double getCreditBalance() { return creditBalance; }
    public void setCreditBalance(double creditBalance) { this.creditBalance = creditBalance; }
}
