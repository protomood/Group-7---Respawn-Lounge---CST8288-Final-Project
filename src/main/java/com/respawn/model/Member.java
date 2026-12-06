package com.ckc.model;

/**
 * Standard co-op member who books equipment and consumes ingredients.
 *
 * @author Mahmoud Abou Salem
 */
public class Member extends User {
    public Member() { super(); }

    public Member(int userId, String name, String email, String passwordHash, double creditBalance) {
        super(userId, name, email, passwordHash, creditBalance);
    }

    @Override
    public String getRole() { return "USER"; }
}
