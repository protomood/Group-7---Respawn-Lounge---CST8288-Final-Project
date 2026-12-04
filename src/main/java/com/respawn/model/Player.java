package com.respawn.model;

/**
 * Concrete user role representing a standard gaming lounge Player.
 *
 * @author Mahmoud Abou Salem
 * @version 1.0
 */
public class Player extends User {
    /**
     * Constructs a Player instance.
     *
     * @param userId        unique user ID
     * @param username      player username
     * @param passwordHash  password credential
     * @param email         email address
     * @param creditBalance starting credit balance
     */
    public Player(int userId, String username, String passwordHash, String email, double creditBalance) {
        super(userId, username, passwordHash, email, creditBalance);
    }

    @Override
    public String getRole() { return "PLAYER"; }
}
