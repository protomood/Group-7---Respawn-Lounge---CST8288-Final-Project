// TransactionFactory.java
package com.respawn.factory;

import com.respawn.model.LedgerTransaction;
import java.time.LocalDateTime;

/**
 * Simple Factory Pattern: Creates standardized {@link LedgerTransaction} instances.
 *
 * @author Avin Malik
 * @version 1.0
 */
public class TransactionFactory {
    /**
     * Instantiates a timestamped ledger transaction.
     *
     * @param userId   member ID
     * @param type     CREDIT or DEBIT
     * @param category transaction category
     * @param amount   credit amount
     * @return constructed {@link LedgerTransaction}
     */
    public static LedgerTransaction createTransaction(int userId, String type, String category, double amount) {
        return new LedgerTransaction(0, userId, type.toUpperCase(), category.toUpperCase(), amount, LocalDateTime.now());
    }
}
