package com.ckc.adapter;

import com.ckc.model.LedgerTransaction;
import java.util.List;

/**
 * Adapter that converts internal LedgerTransaction domain objects into a CSV report string.
 *
 * @author Dhruv Malan
 */
public class CsvLedgerReportAdapter implements ReportExporter {
    @Override
    public String export(List<LedgerTransaction> transactions) {
        StringBuilder sb = new StringBuilder();
        sb.append("TransactionID,UserID,Type,Category,Description,Amount,BillingMonth,Settled\n");
        for (LedgerTransaction tx : transactions) {
            sb.append(tx.getTransactionId()).append(",")
              .append(tx.getUserId()).append(",")
              .append(tx.getType()).append(",")
              .append(tx.getActivityCategory()).append(",")
              .append("\"").append(tx.getDescription().replace("\"", "'")).append("\",")
              .append(tx.getAmount()).append(",")
              .append(tx.getBillingMonth()).append(",")
              .append(tx.isSettled()).append("\n");
        }
        return sb.toString();
    }
}
