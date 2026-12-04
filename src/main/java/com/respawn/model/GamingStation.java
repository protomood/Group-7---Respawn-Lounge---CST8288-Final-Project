// GamingStation.java
package com.respawn.model;

/**
 * Represents a reservable PC rig or console gaming station in the lounge.
 *
 * @author Avin Malik
 * @version 1.0
 */
public class GamingStation {
    private int stationId;
    private String stationName;
    private String platformType;
    private double hourlyCreditCost;
    private String status;
    private int hoursSinceService;

    /**
     * Constructs a GamingStation model object.
     *
     * @param stationId         unique station ID
     * @param stationName       display name of the station
     * @param platformType      hardware platform (e.g., PC RTX 4090, PS5)
     * @param hourlyCreditCost  base hourly credit rate
     * @param status            current operational status
     * @param hoursSinceService cumulative usage hours since last maintenance
     */
    public GamingStation(int stationId, String stationName, String platformType, double hourlyCreditCost, String status, int hoursSinceService) {
        this.stationId = stationId;
        this.stationName = stationName;
        this.platformType = platformType;
        this.hourlyCreditCost = hourlyCreditCost;
        this.status = status;
        this.hoursSinceService = hoursSinceService;
    }

    /** @return station ID */
    public int getStationId() { return stationId; }
    /** @return station name */
    public String getStationName() { return stationName; }
    /** @return hardware platform type */
    public String getPlatformType() { return platformType; }
    /** @return base hourly credit cost */
    public double getHourlyCreditCost() { return hourlyCreditCost; }
    /** @return availability status */
    public String getStatus() { return status; }
    /** @return logged hours since last service */
    public int getHoursSinceService() { return hoursSinceService; }
}
