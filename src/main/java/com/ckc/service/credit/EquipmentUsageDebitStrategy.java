package com.ckc.service.credit;

/**
 * Calculates member debits for kitchen equipment access hours.
 *
 * @author Dhruv Malan
 */
public class EquipmentUsageDebitStrategy implements CreditCalculationStrategy {
    @Override
    public double calculate(double hours, double hourlyRate) {
        return Math.round((hours * hourlyRate) * 100.0) / 100.0;
    }
}
