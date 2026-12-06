package com.ckc.observer;

/**
 * Observer interface for receiving real-time inventory and predictive maintenance alerts.
 *
 * @author Dhruv Malan
 */
public interface KitchenAlertObserver {
    void onAlert(String alertMessage);
}
