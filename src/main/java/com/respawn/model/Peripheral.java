// Peripheral.java
package com.respawn.model;

/**
 * Represents a rentable gaming peripheral (headset, controller, fight stick) in inventory.
 *
 * @author Avin Malik
 * @version 1.0
 */
public class Peripheral {
    private int peripheralId;
    private String itemName;
    private String category;
    private int quantityAvailable;
    private int minThreshold;
    private double creditCost;

    /**
     * Constructs a Peripheral inventory item.
     *
     * @param peripheralId      unique peripheral ID
     * @param itemName          item model name
     * @param category          accessory category
     * @param quantityAvailable current stock count
     * @param minThreshold      low-stock alert threshold
     * @param creditCost        rental cost in lounge credits
     */
    public Peripheral(int peripheralId, String itemName, String category, int quantityAvailable, int minThreshold, double creditCost) {
        this.peripheralId = peripheralId;
        this.itemName = itemName;
        this.category = category;
        this.quantityAvailable = quantityAvailable;
        this.minThreshold = minThreshold;
        this.creditCost = creditCost;
    }

    /** @return peripheral ID */
    public int getPeripheralId() { return peripheralId; }
    /** @return item name */
    public String getItemName() { return itemName; }
    /** @return item category */
    public String getCategory() { return category; }
    /** @return available stock quantity */
    public int getQuantityAvailable() { return quantityAvailable; }
    /** @return minimum stock threshold */
    public int getMinThreshold() { return minThreshold; }
    /** @return credit rental cost */
    public double getCreditCost() { return creditCost; }
}
