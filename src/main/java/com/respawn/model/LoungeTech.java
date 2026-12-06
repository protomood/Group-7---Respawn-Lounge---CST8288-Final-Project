package com.ckc.model;

/**
 * Specialized user who registers equipment, performs maintenance, and fulfills work orders.
 *
 * @author Mahmoud Abou Salem
 */
public class KitchenTech extends User {
    public KitchenTech() { super(); }

    public KitchenTech(int userId, String name, String email, String passwordHash, double creditBalance) {
        super(userId, name, email, passwordHash, creditBalance);
    }

    @Override
    public String getRole() { return "KITCHEN_TECH"; }
}
