// LedgerTransaction.java
package com.respawn.model;

import java.time.LocalDateTime;

/**
 * Represents a single credit or debit entry in a member's monthly ledger.
 *
 * @author Avin Malik
 * @version 1.0
 */
public class LedgerTransaction {
    private int transactionId;
    private int userId;
    private String transactionType;
    private String category;
    private double amount;
    private LocalDateTime createdAt;

    /**
     * Constructs a LedgerTransaction record.
     *
     * @param transactionId   unique transaction ID
     * @param userId          associated user ID
     * @param transactionType CREDIT or DEBIT
     * @param category        BOOKING, DONATION, COACHING, or MAINTENANCE
     * @param amount          credit amount
     * @param createdAt       timestamp of transaction
     */
    public LedgerTransaction(int transactionId, int userId, String transactionType, String category, double amount, LocalDateTime createdAt) {
        this.transactionId = transactionId;
        this.userId = userId;
        this.transactionType = transactionType;
        this.category = category;
        this.amount = amount;
        this.createdAt = createdAt;
    }

    /** @return transaction ID */
    public int getTransactionId() { return transactionId; }
    /** @return user ID */
    public int getUserId() { return userId; }
    /** @return transaction type (CREDIT/DEBIT) */
    public String getTransactionType() { return transactionType; }
    /** @return transaction category */
    public String getCategory() { return category; }
    /** @return credit amount */
    public double getAmount() { return amount; }
    /** @return creation timestamp */
    public LocalDateTime getCreatedAt() { return createdAt; }
}
