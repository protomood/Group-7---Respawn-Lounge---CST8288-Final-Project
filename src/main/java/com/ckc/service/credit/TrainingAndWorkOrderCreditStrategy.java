package com.ckc.service.credit;

/**
 * Calculates credits earned for delivering training sessions or logging maintenance/work order hours.
 *
 * @author Dhruv Malan
 */
public class TrainingAndWorkOrderCreditStrategy implements CreditCalculationStrategy {
    @Override
    public double calculate(double sessionsOrHours, double baseReward) {
        return Math.round((sessionsOrHours * baseReward) * 100.0) / 100.0;
    }
}
