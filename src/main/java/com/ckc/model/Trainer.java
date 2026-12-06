package com.ckc.model;

/**
 * Specialized user who delivers food-safety and equipment training sessions.
 *
 * @author Mahmoud Abou Salem
 */
public class Trainer extends User {
    public Trainer() { super(); }

    public Trainer(int userId, String name, String email, String passwordHash, double creditBalance) {
        super(userId, name, email, passwordHash, creditBalance);
    }

    @Override
    public String getRole() { return "TRAINER"; }
}
