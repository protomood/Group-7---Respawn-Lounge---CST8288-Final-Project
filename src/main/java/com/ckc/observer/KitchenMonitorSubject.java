package com.ckc.observer;

import com.ckc.model.Consumable;
import com.ckc.model.Equipment;
import java.util.ArrayList;
import java.util.List;

/**
 * Subject in the Observer pattern that checks equipment wear hours and consumable stock levels.
 *
 * @author Dhruv Malan
 */
public class KitchenMonitorSubject {
    private final List<KitchenAlertObserver> observers = new ArrayList<>();

    public void attach(KitchenAlertObserver observer) {
        observers.add(observer);
    }

    public void notifyObservers(String message) {
        for (KitchenAlertObserver observer : observers) {
            observer.onAlert(message);
        }
    }

    public void evaluateEquipment(Equipment eq) {
        if (eq.needsMaintenance()) {
            notifyObservers("PREDICTIVE MAINTENANCE ALERT: " + eq.getAssetTag() + " (" + eq.getMake() + " " + eq.getModel()
                    + ") reached " + eq.getWearHours() + "/" + eq.getServiceThresholdHours() + " wear hrs.");
        }
    }

    public void evaluateConsumable(Consumable item) {
        if (item.isLowStock()) {
            notifyObservers("LOW STOCK ALERT: " + item.getItemName() + " is at " + item.getCurrentStock() + " "
                    + item.getUnit() + " (~" + item.getProjectedDaysToDepletion() + " days to depletion).");
        }
    }
}
