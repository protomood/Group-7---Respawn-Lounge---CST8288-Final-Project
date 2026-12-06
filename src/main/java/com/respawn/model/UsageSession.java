package com.ckc.model;

import java.time.LocalDateTime;

/**
 * Domain model representing a kitchen equipment check-in/check-out session.
 *
 * @author Avin Malik
 */
public class UsageSession {
    private int sessionId;
    private int userId;
    private int equipmentId;
    private LocalDateTime checkInTime;
    private LocalDateTime checkOutTime;
    private double elapsedHours;
    private String consumableUsed;
    private double consumableQty;
    private double totalDebit;
    private String status;

    public int getSessionId() { return sessionId; }
    public void setSessionId(int sessionId) { this.sessionId = sessionId; }
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
    public int getEquipmentId() { return equipmentId; }
    public void setEquipmentId(int equipmentId) { this.equipmentId = equipmentId; }
    public LocalDateTime getCheckInTime() { return checkInTime; }
    public void setCheckInTime(LocalDateTime checkInTime) { this.checkInTime = checkInTime; }
    public LocalDateTime getCheckOutTime() { return checkOutTime; }
    public void setCheckOutTime(LocalDateTime checkOutTime) { this.checkOutTime = checkOutTime; }
    public double getElapsedHours() { return elapsedHours; }
    public void setElapsedHours(double elapsedHours) { this.elapsedHours = elapsedHours; }
    public String getConsumableUsed() { return consumableUsed; }
    public void setConsumableUsed(String consumableUsed) { this.consumableUsed = consumableUsed; }
    public double getConsumableQty() { return consumableQty; }
    public void setConsumableQty(double consumableQty) { this.consumableQty = consumableQty; }
    public double getTotalDebit() { return totalDebit; }
    public void setTotalDebit(double totalDebit) { this.totalDebit = totalDebit; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
