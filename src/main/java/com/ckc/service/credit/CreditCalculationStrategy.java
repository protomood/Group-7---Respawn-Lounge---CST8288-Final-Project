package com.ckc.service.credit;

/**
 * Strategy interface for calculating credit rewards and usage debits.
 *
 * @author Dhruv Malan
 */
public interface CreditCalculationStrategy {
    double calculate(double quantityOrHours, double baseRate);
}
