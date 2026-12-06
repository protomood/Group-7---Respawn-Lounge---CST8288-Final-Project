package com.ckc.model;

/**
 * Represents an ingredient or consumable supply tracked in co-op inventory.
 *
 * @author Avin Malik
 */
public class Consumable {
    private int consumableId;
    private String itemName;
    private String unit;
    private double currentStock;
    private double dailyConsumptionRate;
    private double minThreshold;
    private double creditRatePerUnit;

    public Consumable() {}

    /** Calculates projected days remaining until stock depletion. */
    public double getProjectedDaysToDepletion() {
        if (dailyConsumptionRate <= 0) return 999.0;
        return Math.round((currentStock / dailyConsumptionRate) * 10.0) / 10.0;
    }

    public boolean isLowStock() {
        return currentStock <= minThreshold;
    }

    public int getConsumableId() { return consumableId; }
    public void setConsumableId(int consumableId) { this.consumableId = consumableId; }
    public String getItemName() { return itemName; }
    public void setItemName(String itemName) { this.itemName = itemName; }
    public String getUnit() { return unit; }
    public void setUnit(String unit) { this.unit = unit; }
    public double getCurrentStock() { return currentStock; }
    public void setCurrentStock(double currentStock) { this.currentStock = currentStock; }
    public double getDailyConsumptionRate() { return dailyConsumptionRate; }
    public void setDailyConsumptionRate(double dailyConsumptionRate) { this.dailyConsumptionRate = dailyConsumptionRate; }
    public double getMinThreshold() { return minThreshold; }
    public void setMinThreshold(double minThreshold) { this.minThreshold = minThreshold; }
    public double getCreditRatePerUnit() { return creditRatePerUnit; }
    public void setCreditRatePerUnit(double creditRatePerUnit) { this.creditRatePerUnit = creditRatePerUnit; }
}
