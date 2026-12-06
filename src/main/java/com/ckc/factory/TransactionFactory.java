package com.ckc.factory;

import com.ckc.model.LedgerTransaction;
import java.time.YearMonth;

/**
 * Simple Factory for standardized creation of CREDIT and DEBIT ledger entries.
 *
 * @author Avin Malik
 */
public class TransactionFactory {

    public static LedgerTransaction createTransaction(int userId, String type, String category, String description, double amount) {
        LedgerTransaction tx = new LedgerTransaction();
        tx.setUserId(userId);
        tx.setType(type.toUpperCase());
        tx.setActivityCategory(category.toUpperCase());
        tx.setDescription(description);
        tx.setAmount(amount);
        tx.setBillingMonth(YearMonth.now().toString());
        tx.setSettled("CREDIT".equalsIgnoreCase(type));
        return tx;
    }
}
