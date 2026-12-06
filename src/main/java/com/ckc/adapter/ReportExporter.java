package com.ckc.adapter;

import com.ckc.model.LedgerTransaction;
import java.util.List;

/**
 * Target interface in the Adapter pattern for exporting ledger reports.
 *
 * @author Dhruv Malan
 */
public interface ReportExporter {
    String export(List<LedgerTransaction> transactions);
}
