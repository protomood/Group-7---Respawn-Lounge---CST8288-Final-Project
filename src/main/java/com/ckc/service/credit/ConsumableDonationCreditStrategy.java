package com.ckc.service.credit;

/**
 * Calculates credits earned when members donate ingredients or consumables (includes 10% co-op bonus).
 *
 * @author Dhruv Malan
 */
public class ConsumableDonationCreditStrategy implements CreditCalculationStrategy {
    @Override
    public double calculate(double unitsDonated, double ratePerUnit) {
        return Math.round((unitsDonated * ratePerUnit * 1.10) * 100.0) / 100.0;
    }
}
