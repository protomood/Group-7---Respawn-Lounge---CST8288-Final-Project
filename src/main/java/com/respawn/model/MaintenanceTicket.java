// MaintenanceTicket.java
package com.respawn.model;

/**
 * Represents a hardware repair or service ticket assigned to a Lounge-Tech.
 *
 * @author Avin Malik
 * @version 1.0
 */
public class MaintenanceTicket {
    private int ticketId;
    private int stationId;
    private int assignedTechId;
    private String issueDescription;
    private String status;
    private double creditReward;

    /**
     * Constructs a MaintenanceTicket instance.
     *
     * @param ticketId         unique ticket ID
     * @param stationId        affected station ID
     * @param assignedTechId   assigned technician user ID
     * @param issueDescription description of hardware issue
     * @param status           OPEN or COMPLETED
     * @param creditReward     credits awarded upon completion
     */
    public MaintenanceTicket(int ticketId, int stationId, int assignedTechId, String issueDescription, String status, double creditReward) {
        this.ticketId = ticketId;
        this.stationId = stationId;
        this.assignedTechId = assignedTechId;
        this.issueDescription = issueDescription;
        this.status = status;
        this.creditReward = creditReward;
    }

    /** @return ticket ID */
    public int getTicketId() { return ticketId; }
    /** @return station ID */
    public int getStationId() { return stationId; }
    /** @return assigned technician ID */
    public int getAssignedTechId() { return assignedTechId; }
    /** @return issue description */
    public String getIssueDescription() { return issueDescription; }
    /** @return ticket status */
    public String getStatus() { return status; }
    /** @return credit reward */
    public double getCreditReward() { return creditReward; }
}
