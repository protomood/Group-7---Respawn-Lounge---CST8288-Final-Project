package com.ckc.factory;

import com.ckc.model.*;

/**
 * Simple Factory that instantiates the appropriate User subclass based on role.
 *
 * @author Mahmoud Abou Salem
 */
public class UserFactory {

    /**
     * Creates a User subtype matching the specified role string.
     */
    public static User createUser(String role, int userId, String name, String email, String passwordHash, double creditBalance) {
        if (role == null) {
            return new Member(userId, name, email, passwordHash, creditBalance);
        }
        switch (role.toUpperCase()) {
            case "TRAINER":
                return new Trainer(userId, name, email, passwordHash, creditBalance);
            case "KITCHEN_TECH":
                return new KitchenTech(userId, name, email, passwordHash, creditBalance);
            default:
                return new Member(userId, name, email, passwordHash, creditBalance);
        }
    }
}
