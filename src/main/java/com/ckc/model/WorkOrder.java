package com.ckc.model;

/**
 * Represents a maintenance task or a member/external client prep work order.
 *
 * @author Avin Malik
 */
public class WorkOrder {
    private int workOrderId;
    private String orderType;
    private String title;
    private Integer equipmentId;
    private Integer assignedTo;
    private String priority;
    private String status;
    private double creditReward;

    public int getWorkOrderId() { return workOrderId; }
    public void setWorkOrderId(int workOrderId) { this.workOrderId = workOrderId; }
    public String getOrderType() { return orderType; }
    public void setOrderType(String orderType) { this.orderType = orderType; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public Integer getEquipmentId() { return equipmentId; }
    public void setEquipmentId(Integer equipmentId) { this.equipmentId = equipmentId; }
    public Integer getAssignedTo() { return assignedTo; }
    public void setAssignedTo(Integer assignedTo) { this.assignedTo = assignedTo; }
    public String getPriority() { return priority; }
    public void setPriority(String priority) { this.priority = priority; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public double getCreditReward() { return creditReward; }
    public void setCreditReward(double creditReward) { this.creditReward = creditReward; }
}
