package com.ckc.observer;

import java.util.ArrayList;
import java.util.List;

/**
 * Concrete Observer collecting active alerts for display on the Kitchen-Tech dashboard.
 *
 * @author Dhruv Malan
 */
public class MaintenanceAndStockObserver implements KitchenAlertObserver {
    private final List<String> activeAlerts = new ArrayList<>();

    @Override
    public void onAlert(String alertMessage) {
        activeAlerts.add(alertMessage);
    }

    public List<String> getActiveAlerts() {
        return activeAlerts;
    }
}
