package com.ckc.model;

/**
 * Represents a shared commercial kitchen appliance or station.
 *
 * @author Avin Malik
 */
public class Equipment {
    private int equipmentId;
    private String assetTag;
    private String make;
    private String model;
    private String category;
    private double hourlyCreditRate;
    private String status;
    private double wearHours;
    private double serviceThresholdHours;

    public Equipment() {}

    public boolean needsMaintenance() {
        return wearHours >= (serviceThresholdHours * 0.90);
    }

    public int getEquipmentId() { return equipmentId; }
    public void setEquipmentId(int equipmentId) { this.equipmentId = equipmentId; }
    public String getAssetTag() { return assetTag; }
    public void setAssetTag(String assetTag) { this.assetTag = assetTag; }
    public String getMake() { return make; }
    public void setMake(String make) { this.make = make; }
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public double getHourlyCreditRate() { return hourlyCreditRate; }
    public void setHourlyCreditRate(double hourlyCreditRate) { this.hourlyCreditRate = hourlyCreditRate; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public double getWearHours() { return wearHours; }
    public void setWearHours(double wearHours) { this.wearHours = wearHours; }
    public double getServiceThresholdHours() { return serviceThresholdHours; }
    public void setServiceThresholdHours(double serviceThresholdHours) { this.serviceThresholdHours = serviceThresholdHours; }
}
